package com.mycompany.evotingkampus.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pengujian alur kode pemilihan, validasi sesi dan rekap suara. */
class VotingModelTest {
    private VotingModel model;
    private Pemilih rona;
    private Pemilih sinta;

    @BeforeEach
    void siapkanModel() {
        model = VotingModel.denganDataAwal();
        rona = model.loginPemilih("2517052053", "123");
        sinta = model.loginPemilih("2517052054", "123");
    }

    @Test
    void alurVotingNormal() {
        // Arrange
        model.ubahSesi();
        String kode = model.ambilKode(rona);
        // Act
        model.verifikasiKode(rona, kode);
        model.kirimSuara(rona, kode, 1);
        // Assert
        assertTrue(rona.isSudahMemilih());
        assertEquals(1, model.cariKandidat(1).getJumlahSuara());
        assertEquals(1, model.getRekapitulasi().getTotalSuara());
        assertEquals(100.0, model.getRekapitulasi().persentase(model.cariKandidat(1)), 0.001);
    }

    @Test
    void sesiTertutupMenolakPengambilanKode() {
        assertFalse(model.isSesiDibuka());
        assertThrows(IllegalStateException.class, () -> model.ambilKode(rona));
        assertFalse(rona.isSudahMengambilKode());
    }

    @Test
    void sesiTidakBolehDibukaTanpaKandidat() {
        VotingModel kosong = new VotingModel();
        assertThrows(IllegalStateException.class, kosong::ubahSesi);
        assertFalse(kosong.isSesiDibuka());
    }

    @Test
    void satuPemilihSatuKodeDanKodeUnik() {
        model.ubahSesi();
        String pertama = model.ambilKode(rona);
        String kedua = model.ambilKode(sinta);
        assertTrue(pertama.matches("VOTE-[1-9][0-9]{5}"));
        assertNotEquals(pertama, kedua);
        assertEquals(2, model.getJumlahPengambilKode());
        assertEquals(0, model.getJumlahBelumMengambilKode());
        assertThrows(IllegalStateException.class, () -> model.ambilKode(rona));
    }

    @Test
    void kodeMilikPemilihLainDitolak() {
        model.ubahSesi();
        model.ambilKode(rona);
        String kodeSinta = model.ambilKode(sinta);
        assertThrows(IllegalArgumentException.class, () -> model.verifikasiKode(rona, kodeSinta));
        assertThrows(IllegalArgumentException.class, () -> model.kirimSuara(rona, kodeSinta, 1));
        assertEquals(0, model.getRekapitulasi().getTotalSuara());
    }

    @Test
    void kodeKosongDanSalahDitolak() {
        model.ubahSesi();
        model.ambilKode(rona);
        assertThrows(IllegalArgumentException.class, () -> model.verifikasiKode(rona, ""));
        assertThrows(IllegalArgumentException.class, () -> model.verifikasiKode(rona, null));
        assertThrows(IllegalArgumentException.class, () -> model.verifikasiKode(rona, "VOTE-SALAH"));
    }

    @Test
    void suaraGandaDanKodeBekasDitolak() {
        model.ubahSesi();
        String kode = model.ambilKode(rona);
        model.kirimSuara(rona, kode, 1);
        assertThrows(IllegalStateException.class, () -> model.kirimSuara(rona, kode, 2));
        assertThrows(IllegalStateException.class, () -> model.verifikasiKode(rona, kode));
        assertThrows(IllegalArgumentException.class, () -> model.kirimSuara(sinta, kode, 2));
        assertEquals(1, model.getRekapitulasi().getTotalSuara());
    }

    @Test
    void kandidatTidakDitemukanTidakMenghabiskanKode() {
        model.ubahSesi();
        String kode = model.ambilKode(rona);
        assertThrows(IllegalArgumentException.class, () -> model.kirimSuara(rona, kode, 999));
        assertFalse(rona.isSudahMemilih());
        assertDoesNotThrow(() -> model.kirimSuara(rona, kode, 2));
        assertEquals(1, model.cariKandidat(2).getJumlahSuara());
    }

    @Test
    void penutupanSesiSetelahVerifikasiMenolakSuara() {
        model.ubahSesi();
        String kode = model.ambilKode(rona);
        model.verifikasiKode(rona, kode);
        model.ubahSesi();
        assertThrows(IllegalStateException.class, () -> model.verifikasiKode(rona, kode));
        assertThrows(IllegalStateException.class, () -> model.kirimSuara(rona, kode, 1));
        assertEquals(0, model.getRekapitulasi().getTotalSuara());
        model.ubahSesi();
        assertDoesNotThrow(() -> model.kirimSuara(rona, kode, 1));
    }

    @Test
    void pemilihBisaLanjutSetelahLoginUlang() {
        model.ubahSesi();
        String kode = model.ambilKode(rona);
        Pemilih loginUlang = model.loginPemilih("2517052053", "123");
        assertDoesNotThrow(() -> model.verifikasiKode(loginUlang, kode));
        model.kirimSuara(loginUlang, kode, 1);
        assertTrue(loginUlang.isSudahMemilih());
    }

    @Test
    void pemilihSudahAmbilKodeTidakBolehDihapus() {
        model.ubahSesi();
        model.ambilKode(rona);
        assertThrows(IllegalStateException.class, () -> model.hapusPemilih(rona.getId()));
        assertEquals(2, model.getDaftarPemilih().size());
    }

    @Test
    void akunPalsuDanAkunTerhapusDitolak() {
        model.ubahSesi();
        Pemilih palsu = new Pemilih(rona.getId(), "Rona", "123");
        assertThrows(IllegalArgumentException.class, () -> model.ambilKode(palsu));
        assertThrows(IllegalArgumentException.class, () -> model.ambilKode(null));
        model.hapusPemilih(sinta.getId());
        assertThrows(IllegalArgumentException.class, () -> model.ambilKode(sinta));
    }

    @Test
    void rekapTanpaSuaraTidakMembagiNol() {
        Rekapitulasi rekap = model.getRekapitulasi();
        assertEquals(0, rekap.getTotalSuara());
        assertEquals(0.0, rekap.persentase(model.cariKandidat(1)), 0.001);
        assertTrue(rekap.getKandidatUnggul().isEmpty());
    }

    @Test
    void rekapHasilSeri() {
        model.ubahSesi();
        model.kirimSuara(rona, model.ambilKode(rona), 1);
        model.kirimSuara(sinta, model.ambilKode(sinta), 2);
        Rekapitulasi rekap = model.getRekapitulasi();
        assertEquals(2, rekap.getTotalSuara());
        assertEquals(50.0, rekap.persentase(model.cariKandidat(1)), 0.001);
        assertEquals(50.0, rekap.persentase(model.cariKandidat(2)), 0.001);
        assertEquals(2, rekap.getKandidatUnggul().size());
    }

    @Test
    void rekapPemenangTunggal() {
        model.ubahSesi();
        model.kirimSuara(rona, model.ambilKode(rona), 2);
        model.kirimSuara(sinta, model.ambilKode(sinta), 2);
        Rekapitulasi rekap = model.getRekapitulasi();
        assertEquals(1, rekap.getKandidatUnggul().size());
        assertEquals("Budi", rekap.getKandidatUnggul().get(0).getNama());
    }
}
