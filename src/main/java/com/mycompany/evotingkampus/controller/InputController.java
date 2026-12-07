package com.mycompany.evotingkampus.controller;

/** Konversi masukan teks GUI ke tipe yang diperlukan model. */
final class InputController {
    private InputController() { }

    static int nomorKandidat(String masukan) {
        if (masukan == null || masukan.isBlank()) {
            throw new IllegalArgumentException("Nomor kandidat wajib diisi!");
        }
        try {
            return Integer.parseInt(masukan.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Nomor kandidat harus berupa angka dalam rentang integer!", ex);
        }
    }
}
