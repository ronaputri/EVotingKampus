package com.mycompany.evotingkampus.view;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Tampilan tiga langkah pemilihan tanpa validasi atau penghitungan suara. */
public final class PemilihView {
    private final Button logout = new Button("Logout");
    private final Button ambil = new Button("Ambil Kode Pemilihan");
    private final Button cek = new Button("Verifikasi Kode");
    private final Button kirim = new Button("Kirim Suara");
    private final TextField kode = new TextField();
    private final TextField pilihan = new TextField();
    private final Label labelKode = KomponenView.judul("Kode Anda: (belum diambil)", 15);
    private final VBox root;

    /** Membuat halaman pemilih dengan daftar kandidat.
     * @param nama nama pemilih
     * @param teksKandidat daftar kandidat yang akan ditampilkan
     */
    public PemilihView(String nama, String teksKandidat) {
        kode.setPromptText("Masukkan kode di sini");
        pilihan.setPromptText("Nomor kandidat pilihan Anda");
        VBox langkahSatu = KomponenView.bagian("Langkah 1: Ambil Kode", ambil, labelKode);
        VBox langkahDua = KomponenView.bagian("Langkah 2: Verifikasi Kode", KomponenView.barisTombol(kode, cek));
        TextArea daftar = KomponenView.area(teksKandidat);
        daftar.setPrefRowCount(7);
        daftar.setMinHeight(80);
        VBox langkahTiga = KomponenView.bagian("Langkah 3: Pilih Kandidat", daftar,
                KomponenView.barisTombol(pilihan, kirim));
        VBox.setVgrow(langkahTiga, Priority.ALWAYS);
        VBox konten = new VBox(langkahSatu, langkahDua, langkahTiga);
        konten.setMaxWidth(760);
        VBox.setVgrow(konten, Priority.ALWAYS);
        VBox pembungkus = new VBox(konten);
        pembungkus.setAlignment(Pos.TOP_CENTER);
        root = KomponenView.root("MENU PEMILIH  |  " + nama, logout, pembungkus);
    }

    /** Mengembalikan layout pemilih.
     * @return layout pemilih
     */
    public VBox getRoot() { return root; }
    /** Mengembalikan tombol logout.
     * @return tombol logout
     */
    public Button getLogout() { return logout; }
    /** Mengembalikan tombol mengambil kode.
     * @return tombol mengambil kode
     */
    public Button getAmbil() { return ambil; }
    /** Mengembalikan tombol verifikasi.
     * @return tombol verifikasi
     */
    public Button getCek() { return cek; }
    /** Mengembalikan tombol mengirim suara.
     * @return tombol mengirim suara
     */
    public Button getKirim() { return kirim; }
    /** Mengembalikan kode yang diketik.
     * @return kode yang diketik
     */
    public String getKode() { return kode.getText(); }
    /** Mengembalikan nomor kandidat yang diketik.
     * @return nomor kandidat yang diketik
     */
    public String getPilihan() { return pilihan.getText(); }

    /** Menampilkan pesan status kode.
     * @param teks pesan kode
     */
    public void tampilkanKode(String teks) { labelKode.setText(teks); }

    /** Mengatur kontrol yang dapat digunakan pada tahap saat ini.
     * @param bolehAmbil apakah tombol ambil aktif
     * @param bolehVerifikasi apakah kolom dan tombol verifikasi aktif
     * @param bolehPilih apakah kolom dan tombol pilihan aktif
     */
    public void aturKontrol(boolean bolehAmbil, boolean bolehVerifikasi, boolean bolehPilih) {
        ambil.setDisable(!bolehAmbil);
        kode.setDisable(!bolehVerifikasi);
        cek.setDisable(!bolehVerifikasi);
        pilihan.setDisable(!bolehPilih);
        kirim.setDisable(!bolehPilih);
    }
}
