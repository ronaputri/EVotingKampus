package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.model.*;

/** Pemeriksaan tambahan yang dapat berjalan dengan JDK saja, bukan JUnit. */
public final class SmokeCheck {
    private static int pemeriksaan;

    private SmokeCheck() { }

    /** Menjalankan pemeriksaan dasar model serta konversi input.
     * @param args argumen command line (tidak digunakan)
     */
    public static void main(String[] args) {
        cekAkunDanData();
        cekVoting();
        cekInput();
        cekHapusKandidat();
        System.out.println("Smoke check selesai: " + pemeriksaan + " pemeriksaan berhasil.");
    }

    private static void cekAkunDanData() {
        VotingModel model = VotingModel.denganDataAwal();
        cek(model.loginAdmin("admin", "admin123").getNama().equals("Panitia"), "login admin");
        cek(model.loginPemilih("2517052053", "123").getNama().equals("Rona"), "login pemilih");
        tolak(IllegalArgumentException.class, () -> model.loginAdmin("admin", "salah"), "password salah");
        tolak(IllegalArgumentException.class, () -> model.loginPemilih("", "123"), "NPM kosong");
        model.tambahKandidat(3, "Citra", "Visi", "Misi");
        cek(model.cariKandidat(3).getJumlahSuara() == 0, "tambah kandidat");
        tolak(IllegalArgumentException.class, () -> model.tambahKandidat(3, "X", "V", "M"), "nomor duplikat");
        tolak(IllegalArgumentException.class, () -> model.tambahKandidat(0, "X", "V", "M"), "nomor nol");
        tolak(IllegalArgumentException.class, () -> model.tambahKandidat(4, " ", "V", "M"), "nama kosong");
        model.tambahPemilih("2517052055", "Dina", "abc");
        cek(model.loginPemilih("2517052055", "abc").getNama().equals("Dina"), "password batas tiga");
        tolak(IllegalArgumentException.class, () -> model.tambahPemilih("555", "Eka", "ab"), "password pendek");
        tolak(IllegalArgumentException.class, () -> model.tambahPemilih("abc", "Eka", "123"), "NPM bukan angka");
        tolak(IllegalArgumentException.class, () -> model.tambahPemilih("2517052055", "Eka", "123"), "NPM ganda");
        model.hapusPemilih("2517052055");
        tolak(IllegalArgumentException.class, () -> model.cariPemilih("2517052055"), "hapus pemilih");
        tolak(UnsupportedOperationException.class, () -> model.getDaftarKandidat().clear(), "daftar hanya baca");
        VotingModel kosong = new VotingModel();
        tolak(IllegalStateException.class, kosong::ubahSesi, "sesi tanpa kandidat");
    }

    private static void cekVoting() {
        VotingModel model = VotingModel.denganDataAwal();
        Pemilih rona = model.loginPemilih("2517052053", "123");
        Pemilih sinta = model.loginPemilih("2517052054", "123");
        cek(model.getRekapitulasi().persentase(model.cariKandidat(1)) == 0, "persentase nol");
        tolak(IllegalStateException.class, () -> model.ambilKode(rona), "sesi tertutup");
        model.ubahSesi();
        String kodeRona = model.ambilKode(rona);
        String kodeSinta = model.ambilKode(sinta);
        cek(kodeRona.matches("VOTE-[1-9][0-9]{5}") && !kodeRona.equals(kodeSinta), "kode unik");
        tolak(IllegalStateException.class, () -> model.ambilKode(rona), "ambil kode ganda");
        tolak(IllegalStateException.class, () -> model.hapusPemilih(rona.getId()), "hapus setelah mengambil kode");
        tolak(IllegalArgumentException.class, () -> model.verifikasiKode(rona, kodeSinta), "kode milik orang lain");
        tolak(IllegalArgumentException.class, () -> model.verifikasiKode(rona, ""), "kode kosong");
        tolak(IllegalArgumentException.class, () -> model.kirimSuara(rona, kodeRona, 999), "kandidat tidak ada");
        model.verifikasiKode(rona, kodeRona);
        model.ubahSesi();
        tolak(IllegalStateException.class, () -> model.kirimSuara(rona, kodeRona, 1), "tutup sesi setelah verifikasi");
        model.ubahSesi();
        Pemilih loginUlang = model.loginPemilih(rona.getId(), "123");
        model.verifikasiKode(loginUlang, kodeRona);
        model.kirimSuara(loginUlang, kodeRona, 1);
        cek(rona.isSudahMemilih() && model.cariKandidat(1).getJumlahSuara() == 1, "voting normal setelah login ulang");
        tolak(IllegalStateException.class, () -> model.kirimSuara(rona, kodeRona, 2), "suara ganda");
        tolak(IllegalArgumentException.class, () -> model.kirimSuara(sinta, kodeRona, 2), "kode bekas");
        model.kirimSuara(sinta, kodeSinta, 2);
        Rekapitulasi rekap = model.getRekapitulasi();
        cek(rekap.getTotalSuara() == 2 && rekap.persentase(model.cariKandidat(1)) == 50, "total dan persentase");
        cek(rekap.getKandidatUnggul().size() == 2, "hasil seri");
        cek(model.getJumlahPengambilKode() == 2 && model.getJumlahBelumMengambilKode() == 0, "ringkasan pemilih");
        cek(FormatTampilan.rekap(model.getDaftarKandidat(), rekap).contains("Hasil sementara seri"), "teks rekap");
    }

    private static void cekHapusKandidat() {
        VotingModel model = VotingModel.denganDataAwal();
        model.hapusKandidat(2);
        cek(model.getDaftarKandidat().size() == 1, "hapus kandidat normal");
        tolak(IllegalArgumentException.class, () -> model.hapusKandidat(2), "hapus kandidat tidak ada");
        model.ubahSesi();
        tolak(IllegalStateException.class, () -> model.hapusKandidat(1), "hapus saat sesi terbuka");
        Pemilih akun = model.loginPemilih("2517052053", "123");
        model.kirimSuara(akun, model.ambilKode(akun), 1);
        model.ubahSesi();
        tolak(IllegalStateException.class, () -> model.hapusKandidat(1), "hapus kandidat bersuara");
        cek(model.getRekapitulasi().getTotalSuara() == 1, "suara tetap utuh");
        VotingModel kosong = VotingModel.denganDataAwal();
        kosong.hapusKandidat(1);
        kosong.hapusKandidat(2);
        tolak(IllegalStateException.class, kosong::ubahSesi, "sesi tanpa kandidat setelah hapus");
    }

    private static void cekInput() {
        cek(InputController.nomorKandidat(" 3 ") == 3, "konversi angka normal");
        cek(InputController.nomorKandidat("2147483647") == Integer.MAX_VALUE, "batas integer");
        tolak(IllegalArgumentException.class, () -> InputController.nomorKandidat("2147483648"), "integer overflow");
        tolak(IllegalArgumentException.class, () -> InputController.nomorKandidat("abc"), "input bukan angka");
        tolak(IllegalArgumentException.class, () -> InputController.nomorKandidat(null), "input null");
    }

    private static void cek(boolean kondisi, String nama) {
        if (!kondisi) throw new AssertionError("GAGAL: " + nama);
        pemeriksaan++;
        System.out.println("OK: " + nama);
    }

    private static void tolak(Class<? extends RuntimeException> tipe, Runnable aksi, String nama) {
        try {
            aksi.run();
        } catch (RuntimeException ex) {
            cek(tipe.isInstance(ex), nama);
            return;
        }
        throw new AssertionError("GAGAL (tidak ada exception): " + nama);
    }
}
