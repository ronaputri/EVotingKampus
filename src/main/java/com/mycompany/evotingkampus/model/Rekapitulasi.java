package com.mycompany.evotingkampus.model;

import java.util.List;
import java.util.ArrayList;

/** Menghitung total, persentase dan kandidat unggul termasuk kondisi seri. */
public final class Rekapitulasi {
    private static final double PERSEN_PENUH = 100.0;
    private final List<Kandidat> kandidat;

    /** Membuat penghitung untuk daftar kandidat.
     * @param kandidat daftar kandidat yang akan dihitung
     */
    public Rekapitulasi(List<Kandidat> kandidat) {
        this.kandidat = List.copyOf(kandidat);
    }

    /** Mengembalikan total suara masuk.
     * @return total suara masuk
     */
    public int getTotalSuara() {
        int total = 0;
        for (Kandidat calon : kandidat) total += calon.getJumlahSuara();
        return total;
    }

    /** Menghitung bagian suara kandidat, aman ketika belum ada suara.
     * @param calon kandidat yang dihitung
     * @return persentase suara
     */
    public double persentase(Kandidat calon) {
        int total = getTotalSuara();
        return total == 0 ? 0 : calon.getJumlahSuara() * PERSEN_PENUH / total;
    }

    /** Mengembalikan semua kandidat dengan suara terbanyak; kosong jika belum ada suara.
     * @return semua kandidat dengan suara terbanyak; kosong jika belum ada suara
     */
    public List<Kandidat> getKandidatUnggul() {
        List<Kandidat> unggul = new ArrayList<>();
        int terbanyak = 0;
        for (Kandidat calon : kandidat) {
            int suara = calon.getJumlahSuara();
            if (suara > terbanyak) {
                unggul.clear();
                terbanyak = suara;
            }
            if (suara > 0 && suara == terbanyak) unggul.add(calon);
        }
        return List.copyOf(unggul);
    }
}
