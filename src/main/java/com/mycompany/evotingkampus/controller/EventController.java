package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.view.JendelaView;

/** Menangani exception validasi dari aksi GUI melalui dialog bersama. */
final class EventController {
    private final JendelaView jendela;

    EventController(JendelaView jendela) { this.jendela = jendela; }

    void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            jendela.kesalahan(ex.getMessage());
        }
    }
}
