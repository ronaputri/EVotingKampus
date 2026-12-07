package com.mycompany.evotingkampus.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pengujian autentikasi dan pengelolaan data pemilihan. */
class AkunDanDataTest {
    private VotingModel model;

    @BeforeEach
    void siapkanModel() { model = VotingModel.denganDataAwal(); }

    @Test
    void loginAdminDanPemilihBenar() {
        // Arrange: model dengan akun demo
        // Act
        Admin admin = model.loginAdmin("admin", "admin123");
        Pemilih pemilih = model.loginPemilih("2517052053", "123");
        // Assert
        assertEquals("Panitia", admin.getNama());
        assertEquals("Rona", pemilih.getNama());
        assertEquals("Pemilih", pemilih.getPeran());
    }

    @Test
    void loginSalahDanKosongDitolak() {
        assertThrows(IllegalArgumentException.class, () -> model.loginAdmin("admin", "salah"));
        assertThrows(IllegalArgumentException.class, () -> model.loginAdmin("", "admin123"));
        assertThrows(IllegalArgumentException.class, () -> model.loginPemilih("2517052053", ""));
        assertThrows(IllegalArgumentException.class, () -> model.loginPemilih("999", "123"));
        assertThrows(IllegalArgumentException.class, () -> model.loginPemilih("2517052053", "salah"));
    }

    @Test
    void tambahKandidatNormal() {
        model.tambahKandidat(3, "Citra", "Visi", "Misi");
        assertEquals(3, model.getDaftarKandidat().size());
        assertEquals("Citra", model.cariKandidat(3).getNama());
        assertEquals(0, model.cariKandidat(3).getJumlahSuara());
    }

    @Test
    void nomorKandidatBatasPositif() {
        VotingModel kosong = new VotingModel();
        kosong.tambahKandidat(1, "A", "Visi", "Misi");
        kosong.tambahKandidat(Integer.MAX_VALUE, "B", "Visi", "Misi");
        assertEquals(2, kosong.getDaftarKandidat().size());
        assertThrows(IllegalArgumentException.class, () -> kosong.tambahKandidat(0, "C", "V", "M"));
        assertThrows(IllegalArgumentException.class, () -> kosong.tambahKandidat(-1, "C", "V", "M"));
    }

    @Test
    void kandidatDuplikatDanKosongDitolak() {
        assertThrows(IllegalArgumentException.class, () -> model.tambahKandidat(1, "A", "V", "M"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahKandidat(3, " ", "V", "M"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahKandidat(3, "A", null, "M"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahKandidat(3, "A", "V", ""));
        assertEquals(2, model.getDaftarKandidat().size());
    }

    @Test
    void passwordBatasTigaKarakter() {
        model.tambahPemilih("2517052055", "Dina", "abc");
        assertEquals("Dina", model.loginPemilih("2517052055", "abc").getNama());
        assertThrows(IllegalArgumentException.class, () -> model.tambahPemilih("2517052056", "Eka", "ab"));
    }

    @Test
    void npmDuplikatDanInputTidakValidDitolak() {
        assertThrows(IllegalArgumentException.class, () -> model.tambahPemilih(" 2517052053 ", "A", "123"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahPemilih("abc", "A", "123"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahPemilih("", "A", "123"));
        assertThrows(IllegalArgumentException.class, () -> model.tambahPemilih("999", null, "123"));
        assertEquals(2, model.getDaftarPemilih().size());
    }

    @Test
    void hapusPemilihBelumAmbilKode() {
        model.hapusPemilih("2517052054");
        assertEquals(1, model.getDaftarPemilih().size());
        assertThrows(IllegalArgumentException.class, () -> model.loginPemilih("2517052054", "123"));
        assertThrows(IllegalArgumentException.class, () -> model.hapusPemilih("2517052054"));
    }

    @Test
    void daftarTidakBisaDimodifikasiDariLuar() {
        assertThrows(UnsupportedOperationException.class, () -> model.getDaftarPemilih().clear());
        assertThrows(UnsupportedOperationException.class, () -> model.getDaftarKandidat().clear());
    }
}
