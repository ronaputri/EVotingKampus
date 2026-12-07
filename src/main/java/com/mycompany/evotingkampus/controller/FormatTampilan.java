package com.mycompany.evotingkampus.controller;

import com.mycompany.evotingkampus.model.*;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/** Mengubah data model menjadi teks yang dapat dibaca pengguna. */
final class FormatTampilan {
    private FormatTampilan() { }

    /** Menyusun daftar kandidat.
     * @param kandidat daftar kandidat
     * @return teks kandidat, visi, dan misi
     */
    static String kandidat(List<Kandidat> kandidat) {
        if (kandidat.isEmpty()) return "Belum ada kandidat.";
        StringBuilder teks = new StringBuilder();
        for (Kandidat calon : kandidat) {
            teks.append(calon.getNomorUrut()).append(". ").append(calon.getNama())
                .append("\n   Visi: ").append(calon.getVisi())
                .append("\n   Misi: ").append(calon.getMisi()).append("\n\n");
        }
        return teks.toString();
    }

    /** Menyusun daftar pemilih beserta ringkasan.
     * @param pemilih daftar pemilih
     * @param jumlahAmbil jumlah pengambil kode dari model
     * @param jumlahBelumAmbil jumlah yang belum mengambil kode dari model
     * @return teks daftar dan jumlah pemilih
     */
    static String pemilih(List<Pemilih> pemilih, int jumlahAmbil, int jumlahBelumAmbil) {
        if (pemilih.isEmpty()) return "Belum ada pemilih terdaftar.";
        StringBuilder teks = new StringBuilder();
        int nomor = 1;
        for (Pemilih akun : pemilih) {
            teks.append(nomor++).append(". ").append(akun.getId()).append(" - ").append(akun.getNama())
                .append(" (").append(statusPemilih(akun)).append(")\n");
        }
        teks.append("\nTotal pemilih terdaftar : ").append(pemilih.size())
            .append("\nSudah mengambil kode    : ").append(jumlahAmbil)
            .append("\nBelum mengambil kode    : ").append(jumlahBelumAmbil);
        return teks.toString();
    }

    private static String statusPemilih(Pemilih akun) {
        if (akun.isSudahMemilih()) return "Sudah memilih";
        return akun.isSudahMengambilKode() ? "Sudah mengambil kode" : "Belum mengambil kode";
    }

    /** Menyusun hasil perhitungan rekap dari model.
     * @param kandidat daftar kandidat
     * @param rekap penghitung hasil dari model
     * @return teks hasil suara dan kandidat unggul
     */
    static String rekap(List<Kandidat> kandidat, Rekapitulasi rekap) {
        StringBuilder teks = new StringBuilder();
        for (Kandidat calon : kandidat) {
            teks.append(String.format(Locale.ROOT, "No %d - %s : %d suara (%.1f%%)%n",
                    calon.getNomorUrut(), calon.getNama(), calon.getJumlahSuara(), rekap.persentase(calon)));
        }
        teks.append("\nTotal suara masuk: ").append(rekap.getTotalSuara()).append('\n');
        List<Kandidat> unggul = rekap.getKandidatUnggul();
        if (unggul.isEmpty()) teks.append("Belum ada suara masuk.");
        else teks.append(unggul.size() == 1 ? "Kandidat unggul: " : "Hasil sementara seri: ")
                .append(unggul.stream().map(Kandidat::getNama).collect(Collectors.joining(", ")));
        return teks.toString();
    }
}
