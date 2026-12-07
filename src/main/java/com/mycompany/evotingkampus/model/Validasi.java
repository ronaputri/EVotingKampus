package com.mycompany.evotingkampus.model;

/** Aturan dasar input yang dipakai bersama oleh model. */
final class Validasi {
    private static final int MIN_PASSWORD = 3;

    private Validasi() { }

    static String wajib(String nilai, String namaKolom) {
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException(namaKolom + " wajib diisi!");
        }
        return nilai.trim();
    }

    static String password(String nilai) {
        wajib(nilai, "Password");
        if (nilai.length() < MIN_PASSWORD) {
            throw new IllegalArgumentException("Password minimal " + MIN_PASSWORD + " karakter!");
        }
        return nilai;
    }

    static String npm(String nilai) {
        String npm = wajib(nilai, "NPM");
        if (!npm.matches("[0-9]+")) {
            throw new IllegalArgumentException("NPM harus berupa angka!");
        }
        return npm;
    }
}
