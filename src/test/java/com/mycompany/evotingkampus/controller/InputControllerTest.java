package com.mycompany.evotingkampus.controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pengujian konversi input angka dari GUI tanpa menjalankan JavaFX. */
class InputControllerTest {
    @Test
    void konversiNormal() {
        assertEquals(3, InputController.nomorKandidat(" 3 "));
    }

    @Test
    void konversiBatasInteger() {
        assertEquals(Integer.MAX_VALUE, InputController.nomorKandidat("2147483647"));
        assertEquals(0, InputController.nomorKandidat("0")); // Aturan positif diterapkan oleh model.
    }

    @Test
    void konversiTidakValidMelemparException() {
        assertThrows(IllegalArgumentException.class, () -> InputController.nomorKandidat("abc"));
        assertThrows(IllegalArgumentException.class, () -> InputController.nomorKandidat(""));
        assertThrows(IllegalArgumentException.class, () -> InputController.nomorKandidat(null));
        assertThrows(IllegalArgumentException.class, () -> InputController.nomorKandidat("2147483648"));
    }
}
