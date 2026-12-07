package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.model.*;
import com.mycompany.evotingkampus.view.*;

/** Menghubungkan tiga langkah voting dengan validasi model. */
final class PemilihController {
    private final VotingModel model;
    private final JendelaView jendela;
    private final Pemilih pemilih;
    private final PemilihView view;
    private final EventController event;
    private final Runnable logout;
    private String kodeTerverifikasi;

    PemilihController(VotingModel model, JendelaView jendela, Pemilih pemilih, Runnable logout) {
        this.model = model;
        this.jendela = jendela;
        this.pemilih = pemilih;
        this.logout = logout;
        view = new PemilihView(pemilih.getNama(), FormatTampilan.kandidat(model.getDaftarKandidat()));
        event = new EventController(jendela);
    }

    void tampilkan() {
        aturTahapAwal();
        view.getLogout().setOnAction(e -> logout.run());
        view.getAmbil().setOnAction(e -> event.jalankan(this::ambilKode));
        view.getCek().setOnAction(e -> event.jalankan(this::verifikasi));
        view.getKirim().setOnAction(e -> event.jalankan(this::kirimSuara));
        jendela.tampilkan(view.getRoot());
    }

    private void aturTahapAwal() {
        if (pemilih.isSudahMemilih()) {
            view.tampilkanKode("Anda sudah memberikan suara. Terima kasih!");
            view.aturKontrol(false, false, false);
        } else if (pemilih.isSudahMengambilKode()) {
            view.tampilkanKode("Kode sudah diambil. Masukkan kembali kode sebelumnya.");
            view.aturKontrol(false, true, false);
        } else {
            view.aturKontrol(true, false, false);
        }
    }

    private void ambilKode() {
        String kode = model.ambilKode(pemilih);
        view.tampilkanKode("Kode Anda: " + kode);
        view.aturKontrol(false, true, false);
        jendela.informasi("Kode Anda: " + kode + "\nCatat kode ini sebelum melanjutkan.");
    }

    private void verifikasi() {
        model.verifikasiKode(pemilih, view.getKode());
        kodeTerverifikasi = view.getKode().trim();
        view.aturKontrol(false, false, true);
        jendela.informasi("Kode valid. Silakan pilih kandidat.");
    }

    private void kirimSuara() {
        int nomor = InputController.nomorKandidat(view.getPilihan());
        Kandidat calon = model.cariKandidat(nomor);
        if (jendela.konfirmasi("Yakin memilih " + calon.getNama() + "?")) {
            model.kirimSuara(pemilih, kodeTerverifikasi, nomor);
            view.aturKontrol(false, false, false);
            jendela.informasi("Pemilihan berhasil dilakukan. Terima kasih!");
            logout.run();
        }
    }
}
