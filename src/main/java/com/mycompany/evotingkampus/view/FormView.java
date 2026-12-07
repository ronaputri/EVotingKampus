package com.mycompany.evotingkampus.view;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Form input bersama untuk penambahan kandidat dan pemilih. */
public final class FormView {
    private final List<TextField> kolom = new ArrayList<>();
    private final Button simpan;
    private final VBox root;

    /** Membuat form berisi kolom teks atau password.
     * @param judul judul form
     * @param teksTombol label tombol penyimpanan
     * @param labelKolom label tiap kolom; label Password awal menjadi PasswordField
     */
    public FormView(String judul, String teksTombol, String... labelKolom) {
        GridPane grid = KomponenView.grid();
        for (int indeks = 0; indeks < labelKolom.length; indeks++) {
            String label = labelKolom[indeks];
            TextField input = label.equals("Password awal") ? new PasswordField() : new TextField();
            kolom.add(input);
            KomponenView.baris(grid, indeks, label, input);
        }
        simpan = new Button(teksTombol);
        root = KomponenView.bagian(judul, grid, simpan);
    }

    /** Mengembalikan layout form.
     * @return layout form
     */
    public VBox getRoot() { return root; }
    /** Mengembalikan tombol simpan.
     * @return tombol simpan
     */
    public Button getSimpan() { return simpan; }
    /** Mengambil nilai berdasarkan urutan kolom.
     * @param indeks indeks kolom mulai dari nol
     * @return nilai input
     * @throws IndexOutOfBoundsException jika indeks di luar form
     */
    public String nilai(int indeks) { return kolom.get(indeks).getText(); }
    /** Mengosongkan kolom setelah penyimpanan berhasil. */
    public void bersihkan() { kolom.forEach(TextField::clear); }
}
