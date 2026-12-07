package com.mycompany.evotingkampus.view;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/** Tampilan daftar dan form hapus yang digunakan untuk kandidat maupun pemilih. */
public final class DaftarDataView {
    private final TextArea area = KomponenView.area("");
    private final TextField identitas = new TextField();
    private final Button hapus;
    private final VBox root;

    /** Membuat halaman daftar dengan kolom penghapusan.
     * @param jenis nama jenis data (Kandidat atau Pemilih)
     * @param labelIdentitas label identitas (Nomor urut atau NPM)
     * @param teks daftar awal yang ditampilkan
     */
    public DaftarDataView(String jenis, String labelIdentitas, String teks) {
        area.setText(teks);
        identitas.setPromptText(labelIdentitas + " yang akan dihapus");
        hapus = new Button("Hapus " + jenis);
        root = KomponenView.bagian("Daftar " + jenis, area,
                new Label("Isi " + labelIdentitas + " untuk menghapus:"),
                KomponenView.barisTombol(identitas, hapus));
    }

    /** Mengembalikan layout daftar.
     * @return layout daftar
     */
    public VBox getRoot() { return root; }
    /** Mengembalikan teks identitas yang dimasukkan pengguna.
     * @return teks identitas
     */
    public String getIdentitas() { return identitas.getText(); }
    /** Mengembalikan tombol hapus.
     * @return tombol hapus
     */
    public Button getHapus() { return hapus; }
    /** Menampilkan daftar terbaru dan membersihkan input.
     * @param teks daftar terbaru
     */
    public void perbarui(String teks) { area.setText(teks); identitas.clear(); }
}
