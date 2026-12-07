package com.mycompany.evotingkampus.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Menyimpan daftar akun dan kandidat selama aplikasi berjalan. */
final class DataPemilihan {
    private final Map<Integer, Kandidat> kandidat = new LinkedHashMap<>();
    private final Map<String, Pemilih> pemilih = new LinkedHashMap<>();

    void tambahKandidat(Kandidat baru) {
        if (kandidat.putIfAbsent(baru.getNomorUrut(), baru) != null) {
            throw new IllegalArgumentException("Nomor urut sudah dipakai!");
        }
    }

    void hapusKandidat(int nomor) {
        Kandidat calon = cariKandidat(nomor);
        if (calon.getJumlahSuara() > 0) {
            throw new IllegalStateException("Kandidat sudah memperoleh suara sehingga tidak boleh dihapus.");
        }
        kandidat.remove(nomor);
    }

    void tambahPemilih(Pemilih baru) {
        if (pemilih.putIfAbsent(baru.getId(), baru) != null) {
            throw new IllegalArgumentException("NPM sudah terdaftar!");
        }
    }

    Kandidat cariKandidat(int nomor) {
        Kandidat hasil = kandidat.get(nomor);
        if (hasil == null) throw new IllegalArgumentException("Nomor kandidat tidak ditemukan.");
        return hasil;
    }

    Pemilih cariPemilih(String npm) {
        Pemilih hasil = pemilih.get(Validasi.npm(npm));
        if (hasil == null) throw new IllegalArgumentException("NPM tidak terdaftar!");
        return hasil;
    }

    void hapusPemilih(String npm) {
        Pemilih akun = cariPemilih(npm);
        if (akun.isSudahMengambilKode()) {
            throw new IllegalStateException("Pemilih sudah mengambil kode sehingga tidak boleh dihapus.");
        }
        pemilih.remove(akun.getId());
    }

    List<Kandidat> daftarKandidat() { return List.copyOf(kandidat.values()); }
    List<Pemilih> daftarPemilih() { return List.copyOf(pemilih.values()); }
}
