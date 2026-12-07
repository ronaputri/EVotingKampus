package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.model.*;
import com.mycompany.evotingkampus.view.*;

/** Mengatur login dan perpindahan halaman sesuai peran pengguna. */
public final class AppController {
    private final VotingModel model;
    private final JendelaView jendela;
    private final EventController event;

    /** Menghubungkan model dan jendela.
     * @param model data dan aturan pemilihan
     * @param jendela jendela tampilan utama
     */
    public AppController(VotingModel model, JendelaView jendela) {
        this.model = model;
        this.jendela = jendela;
        event = new EventController(jendela);
    }

    /** Menampilkan halaman login dan menghubungkan event tombol. */
    public void mulai() {
        LoginView view = new LoginView();
        view.getAdmin().setOnAction(e -> event.jalankan(() -> loginAdmin(view)));
        view.getPemilih().setOnAction(e -> event.jalankan(() -> loginPemilih(view)));
        jendela.tampilkan(view.getRoot());
    }

    private void loginAdmin(LoginView view) {
        Admin admin = model.loginAdmin(view.getId(), view.getPassword());
        new AdminController(model, jendela, admin, this::mulai).tampilkan();
    }

    private void loginPemilih(LoginView view) {
        Pemilih pemilih = model.loginPemilih(view.getId(), view.getPassword());
        new PemilihController(model, jendela, pemilih, this::mulai).tampilkan();
    }
}
