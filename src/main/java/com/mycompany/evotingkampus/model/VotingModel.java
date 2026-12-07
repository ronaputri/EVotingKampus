package com.mycompany.evotingkampus.model;

import java.util.List;

/** Pintu akses controller ke akun, kandidat, sesi, dan rekapitulasi. */
public final class VotingModel {
    private final Admin admin = new Admin("admin", "Panitia", "admin123");
    private final DataPemilihan data = new DataPemilihan();
    private final SesiVoting sesi = new SesiVoting();

    /** Membuat model kosong dengan akun admin demo. */
    public VotingModel() { }

    /** Mengembalikan model dengan data awal yang sama seperti proyek sebelumnya.
     * @return model dengan data awal yang sama seperti proyek sebelumnya
     */
    public static VotingModel denganDataAwal() {
        VotingModel model = new VotingModel();
        model.tambahKandidat(1, "Andi", "Kampus aktif", "Perbanyak kegiatan");
        model.tambahKandidat(2, "Budi", "Kampus inovatif", "Dukung riset mahasiswa");
        model.tambahPemilih("2517052053", "Rona", "123");
        model.tambahPemilih("2517052054", "Sinta", "123");
        return model;
    }

    /** Memvalidasi akun panitia.
     * @param id ID login
     * @param password password login
     * @return akun admin
     * @throws IllegalArgumentException jika login tidak valid
     */
    public Admin loginAdmin(String id, String password) {
        String identitas = Validasi.wajib(id, "ID");
        Validasi.wajib(password, "Password");
        if (!admin.getId().equals(identitas) || !admin.cekPassword(password)) {
            throw new IllegalArgumentException("ID atau password admin salah!");
        }
        return admin;
    }

    /** Memvalidasi akun mahasiswa.
     * @param npm NPM login
     * @param password password login
     * @return akun pemilih
     * @throws IllegalArgumentException jika login tidak valid
     */
    public Pemilih loginPemilih(String npm, String password) {
        Validasi.wajib(password, "Password");
        Pemilih akun = data.cariPemilih(npm);
        if (!akun.cekPassword(password)) throw new IllegalArgumentException("Password pemilih salah!");
        return akun;
    }

    /** Mendaftarkan kandidat unik.
     * @param nomor nomor urut positif
     * @param nama nama kandidat
     * @param visi visi kandidat
     * @param misi misi kandidat
     * @throws IllegalArgumentException jika input salah atau nomor duplikat
     */
    public void tambahKandidat(int nomor, String nama, String visi, String misi) {
        data.tambahKandidat(new Kandidat(nomor, nama, visi, misi));
    }

    /** Menghapus kandidat tanpa suara ketika sesi voting tertutup.
     * @param nomor nomor urut kandidat yang dihapus
     * @throws IllegalArgumentException jika nomor kandidat tidak ditemukan
     * @throws IllegalStateException jika sesi dibuka atau kandidat sudah memperoleh suara
     */
    public void hapusKandidat(int nomor) {
        if (sesi.isDibuka()) {
            throw new IllegalStateException("Tutup sesi voting sebelum menghapus kandidat.");
        }
        data.hapusKandidat(nomor);
    }

    /** Mendaftarkan mahasiswa.
     * @param npm NPM unik
     * @param nama nama mahasiswa
     * @param password password awal
     * @throws IllegalArgumentException jika data tidak valid atau NPM duplikat
     */
    public void tambahPemilih(String npm, String nama, String password) {
        data.tambahPemilih(new Pemilih(npm, nama, password));
    }

    /** Mencari pemilih terdaftar.
     * @param npm NPM pencarian
     * @return pemilih terdaftar
     * @throws IllegalArgumentException jika tidak ditemukan
     */
    public Pemilih cariPemilih(String npm) { return data.cariPemilih(npm); }

    /** Menghapus pemilih yang belum mengambil kode.
     * @param npm NPM yang dihapus
     * @throws IllegalArgumentException jika NPM tidak ditemukan
     * @throws IllegalStateException jika kode sudah diambil
     */
    public void hapusPemilih(String npm) { data.hapusPemilih(npm); }

    /** Mencari kandidat berdasarkan nomor.
     * @param nomor nomor kandidat
     * @return kandidat terdaftar
     * @throws IllegalArgumentException jika kandidat tidak ditemukan
     */
    public Kandidat cariKandidat(int nomor) { return data.cariKandidat(nomor); }

    /** Mengembalikan daftar kandidat yang tidak dapat ditambah dari luar model.
     * @return daftar kandidat yang tidak dapat ditambah dari luar model
     */
    public List<Kandidat> getDaftarKandidat() { return data.daftarKandidat(); }
    /** Mengembalikan daftar pemilih yang tidak dapat ditambah dari luar model.
     * @return daftar pemilih yang tidak dapat ditambah dari luar model
     */
    public List<Pemilih> getDaftarPemilih() { return data.daftarPemilih(); }
    /** Mengembalikan status sesi voting.
     * @return status sesi voting
     */
    public boolean isSesiDibuka() { return sesi.isDibuka(); }

    /** Membuka atau menutup sesi.
     * @throws IllegalStateException jika belum ada kandidat saat membuka sesi
     */
    public void ubahSesi() {
        if (!sesi.isDibuka() && data.daftarKandidat().isEmpty()) {
            throw new IllegalStateException("Tambahkan kandidat sebelum membuka sesi.");
        }
        sesi.ubahStatus();
    }

    /** Menerbitkan satu kode untuk pemilih terdaftar.
     * @param pemilih akun yang sedang login
     * @return kode pemilihan unik
     * @throws IllegalArgumentException jika akun tidak terdaftar
     * @throws IllegalStateException jika sesi tertutup atau kode sudah diambil
     */
    public String ambilKode(Pemilih pemilih) { return sesi.ambilKode(akunTerdaftar(pemilih)); }

    /** Memeriksa kode yang sesuai dengan akun aktif.
     * @param pemilih akun yang sedang login
     * @param kode kode masukan
     * @throws IllegalArgumentException jika akun atau kode tidak valid
     * @throws IllegalStateException jika sesi tertutup atau sudah memilih
     */
    public void verifikasiKode(Pemilih pemilih, String kode) {
        sesi.verifikasi(akunTerdaftar(pemilih), kode);
    }

    /** Mengirim satu suara dan menghanguskan kode.
     * @param pemilih akun yang sedang login
     * @param kode kode pemilihan
     * @param nomor nomor kandidat
     * @throws IllegalArgumentException jika akun, kode atau kandidat salah
     * @throws IllegalStateException jika sesi tertutup atau sudah memilih
     */
    public void kirimSuara(Pemilih pemilih, String kode, int nomor) {
        sesi.kirimSuara(akunTerdaftar(pemilih), kode, data.cariKandidat(nomor));
    }

    private Pemilih akunTerdaftar(Pemilih akun) {
        if (akun == null || data.cariPemilih(akun.getId()) != akun) {
            throw new IllegalArgumentException("Akun pemilih tidak valid.");
        }
        return akun;
    }

    /** Mengembalikan penghitung rekap suara dari kandidat saat ini.
     * @return penghitung rekap suara dari kandidat saat ini
     */
    public Rekapitulasi getRekapitulasi() { return new Rekapitulasi(data.daftarKandidat()); }

    /** Mengembalikan jumlah pemilih yang sudah mengambil kode.
     * @return jumlah pemilih yang sudah mengambil kode
     */
    public int getJumlahPengambilKode() {
        int jumlah = 0;
        for (Pemilih akun : data.daftarPemilih()) if (akun.isSudahMengambilKode()) jumlah++;
        return jumlah;
    }

    /** Menghitung jumlah pemilih yang belum mengambil kode.
     * @return jumlah pemilih yang belum mengambil kode
     */
    public int getJumlahBelumMengambilKode() {
        return data.daftarPemilih().size() - getJumlahPengambilKode();
    }
}
