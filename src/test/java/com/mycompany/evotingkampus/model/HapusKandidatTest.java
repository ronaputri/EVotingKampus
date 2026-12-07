package com.mycompany.evotingkampus.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pengujian penghapusan kandidat dan perlindungan suara. */
class HapusKandidatTest {
    private VotingModel model;

    @BeforeEach
    void siapkanModel() { model = VotingModel.denganDataAwal(); }

    @Test
    void hapusKandidatNormal() {
        model.hapusKandidat(1);
        assertEquals(1, model.getDaftarKandidat().size());
        assertEquals(2, model.getDaftarKandidat().get(0).getNomorUrut());
        assertThrows(IllegalArgumentException.class, () -> model.cariKandidat(1));
    }

    @Test
    void kandidatTidakDitemukanDitolak() {
        assertThrows(IllegalArgumentException.class, () -> model.hapusKandidat(999));
        assertThrows(IllegalArgumentException.class, () -> model.hapusKandidat(0));
        assertEquals(2, model.getDaftarKandidat().size());
    }

    @Test
    void sesiDibukaMenolakPenghapusan() {
        model.ubahSesi();
        assertThrows(IllegalStateException.class, () -> model.hapusKandidat(1));
        assertEquals(2, model.getDaftarKandidat().size());
    }

    @Test
    void kandidatDenganSuaraTidakBolehDihapus() {
        Pemilih pemilih = model.loginPemilih("2517052053", "123");
        model.ubahSesi();
        model.kirimSuara(pemilih, model.ambilKode(pemilih), 1);
        model.ubahSesi();
        assertThrows(IllegalStateException.class, () -> model.hapusKandidat(1));
        assertEquals(1, model.getRekapitulasi().getTotalSuara());
        assertEquals(2, model.getDaftarKandidat().size());
    }

    @Test
    void hapusKandidatTerakhirMencegahPembukaanSesiKosong() {
        model.hapusKandidat(1);
        model.hapusKandidat(2);
        assertTrue(model.getDaftarKandidat().isEmpty());
        assertThrows(IllegalStateException.class, model::ubahSesi);
        model.tambahKandidat(1, "Citra", "Visi", "Misi");
        assertDoesNotThrow(model::ubahSesi);
    }
}
