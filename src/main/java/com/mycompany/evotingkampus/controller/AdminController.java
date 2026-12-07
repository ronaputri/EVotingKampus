package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.model.*;
import com.mycompany.evotingkampus.view.*;
import java.util.List;

/** Menangani event dashboard, form admin dan navigasi konten. */
final class AdminController {
    private final VotingModel model;
    private final JendelaView jendela;
    private final Admin admin;
    private final AdminView view;
    private final EventController event;
    private final Runnable logout;

    AdminController(VotingModel model, JendelaView jendela, Admin admin, Runnable logout) {
        this.model = model;
        this.jendela = jendela;
        this.admin = admin;
        this.logout = logout;
        view = new AdminView(admin.getNama());
        event = new EventController(jendela);
    }

    void tampilkan() {
        hubungkanMenu();
        beranda();
        jendela.tampilkan(view.getRoot());
    }

    private void hubungkanMenu() {
        view.getBeranda().setOnAction(e -> beranda());
        view.getTambahKandidat().setOnAction(e -> formKandidat());
        view.getLihatKandidat().setOnAction(e -> daftarKandidat());
        view.getTambahPemilih().setOnAction(e -> formPemilih());
        view.getLihatPemilih().setOnAction(e -> daftarPemilih());
        view.getRekap().setOnAction(e -> view.tampilkanTeks("Rekapitulasi Suara",
                FormatTampilan.rekap(model.getDaftarKandidat(), model.getRekapitulasi())));
        view.getSesi().setOnAction(e -> event.jalankan(this::ubahSesi));
        view.getLogout().setOnAction(e -> logout.run());
    }

    private void beranda() {
        String status = model.isSesiDibuka() ? "DIBUKA" : "DITUTUP";
        view.statusSesi(status, model.isSesiDibuka() ? "Tutup Sesi Voting" : "Buka Sesi Voting");
        view.tampilkanBeranda(admin.getNama(), model.getDaftarKandidat().size(),
                model.getDaftarPemilih().size(), model.getJumlahPengambilKode(), status);
    }

    private void ubahSesi() {
        model.ubahSesi();
        beranda();
        jendela.informasi("Sesi voting sekarang: " + (model.isSesiDibuka() ? "DIBUKA" : "DITUTUP"));
    }

    private void formKandidat() {
        FormView form = new FormView("Tambah Kandidat", "Simpan Kandidat", "Nomor urut", "Nama", "Visi", "Misi");
        form.getSimpan().setOnAction(e -> event.jalankan(() -> simpanKandidat(form)));
        view.tampilkan(form.getRoot());
    }

    private void simpanKandidat(FormView form) {
        int nomor = InputController.nomorKandidat(form.nilai(0));
        model.tambahKandidat(nomor, form.nilai(1), form.nilai(2), form.nilai(3));
        selesaiSimpan(form, "Kandidat berhasil ditambahkan.");
    }

    private void daftarKandidat() {
        DaftarDataView daftar = new DaftarDataView("Kandidat", "Nomor urut", teksKandidat());
        daftar.getHapus().setOnAction(e -> event.jalankan(() -> hapusKandidat(daftar)));
        view.tampilkan(daftar.getRoot());
    }

    private String teksKandidat() {
        return FormatTampilan.kandidat(model.getDaftarKandidat());
    }

    private void hapusKandidat(DaftarDataView daftar) {
        int nomor = InputController.nomorKandidat(daftar.getIdentitas());
        Kandidat calon = model.cariKandidat(nomor);
        if (jendela.konfirmasi("Hapus kandidat " + calon.getNama() + " (No. " + nomor + ")?")) {
            model.hapusKandidat(nomor);
            daftar.perbarui(teksKandidat());
            jendela.informasi("Kandidat berhasil dihapus.");
        }
    }

    private void formPemilih() {
        FormView form = new FormView("Tambah Pemilih", "Daftarkan Pemilih", "NPM", "Nama", "Password awal");
        form.getSimpan().setOnAction(e -> event.jalankan(() -> simpanPemilih(form)));
        view.tampilkan(form.getRoot());
    }

    private void simpanPemilih(FormView form) {
        model.tambahPemilih(form.nilai(0), form.nilai(1), form.nilai(2));
        selesaiSimpan(form, "Pemilih berhasil didaftarkan.");
    }

    private void selesaiSimpan(FormView form, String pesan) {
        form.bersihkan();
        jendela.informasi(pesan);
    }

    private void daftarPemilih() {
        DaftarDataView daftar = new DaftarDataView("Pemilih", "NPM", teksPemilih());
        daftar.getHapus().setOnAction(e -> event.jalankan(() -> hapusPemilih(daftar)));
        view.tampilkan(daftar.getRoot());
    }

    private String teksPemilih() {
        List<Pemilih> daftar = model.getDaftarPemilih();
        int pengambil = model.getJumlahPengambilKode();
        return FormatTampilan.pemilih(daftar, pengambil, model.getJumlahBelumMengambilKode());
    }

    private void hapusPemilih(DaftarDataView daftar) {
        Pemilih akun = model.cariPemilih(daftar.getIdentitas());
        if (jendela.konfirmasi("Hapus pemilih " + akun.getNama() + " (" + akun.getId() + ")?")) {
            model.hapusPemilih(akun.getId());
            daftar.perbarui(teksPemilih());
            jendela.informasi("Pemilih berhasil dihapus.");
        }
    }
}
