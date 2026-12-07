package com.mycompany.evotingkampus.model;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Mengatur sesi, penerbitan, kepemilikan dan penggunaan kode sekali pakai. */
final class SesiVoting {
    private static final int KODE_MIN = 100_000;
    private static final int JUMLAH_KODE = 900_000;
    private final SecureRandom acak = new SecureRandom();
    private final Map<String, String> kodeAktif = new HashMap<>();
    private final Set<String> kodeTerbit = new HashSet<>();
    private boolean dibuka;

    boolean isDibuka() { return dibuka; }
    void ubahStatus() { dibuka = !dibuka; }

    String ambilKode(Pemilih pemilih) {
        pastikanDibuka();
        pastikanBelumMemilih(pemilih);
        if (pemilih.isSudahMengambilKode()) {
            throw new IllegalStateException("NPM ini sudah mengambil kode. Gunakan kode sebelumnya.");
        }
        String kode = buatKode();
        kodeAktif.put(pemilih.getId(), kode);
        pemilih.tandaiMengambilKode();
        return kode;
    }

    void verifikasi(Pemilih pemilih, String masukan) {
        pastikanDibuka();
        pastikanBelumMemilih(pemilih);
        String kode = Validasi.wajib(masukan, "Kode");
        if (!kode.equals(kodeAktif.get(pemilih.getId()))) {
            throw new IllegalArgumentException("Kode tidak valid, bukan milik Anda, atau sudah dipakai.");
        }
    }

    void kirimSuara(Pemilih pemilih, String kode, Kandidat kandidat) {
        verifikasi(pemilih, kode);
        kandidat.tambahSuara();
        pemilih.tandaiMemilih();
        // Hubungan akun-kode dihapus setelah suara masuk; pilihan tidak dicatat per akun.
        kodeAktif.remove(pemilih.getId());
    }

    private void pastikanDibuka() {
        if (!dibuka) throw new IllegalStateException("Sesi voting belum dibuka atau sudah ditutup.");
    }

    private void pastikanBelumMemilih(Pemilih pemilih) {
        if (pemilih.isSudahMemilih()) throw new IllegalStateException("Anda sudah memberikan suara.");
    }

    private String buatKode() {
        if (kodeTerbit.size() >= JUMLAH_KODE) {
            throw new IllegalStateException("Kapasitas kode pemilihan habis.");
        }
        String kode;
        do {
            kode = "VOTE-" + (KODE_MIN + acak.nextInt(JUMLAH_KODE));
        } while (!kodeTerbit.add(kode));
        return kode;
    }
}
