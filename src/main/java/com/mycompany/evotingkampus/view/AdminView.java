package com.mycompany.evotingkampus.view;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Kerangka dashboard admin dan navigasi antarmuka. */
public final class AdminView {
    private final Button beranda = new Button("Beranda");
    private final Button tambahKandidat = new Button("Tambah Kandidat");
    private final Button lihatKandidat = new Button("Lihat / Hapus Kandidat");
    private final Button tambahPemilih = new Button("Tambah Pemilih");
    private final Button lihatPemilih = new Button("Lihat / Hapus Pemilih");
    private final Button rekap = new Button("Rekapitulasi");
    private final Button sesi = new Button();
    private final Button logout = new Button("Logout");
    private final Label status = new Label();
    private final VBox konten = new VBox();
    private final VBox root;

    /** Membuat dashboard admin.
     * @param nama nama admin yang sedang login
     */
    public AdminView(String nama) {
        HBox.setHgrow(konten, Priority.ALWAYS);
        HBox badan = new HBox(sidebar(), new Separator(Orientation.VERTICAL), konten);
        root = KomponenView.root("MENU ADMIN  |  " + nama, status, badan);
    }

    private VBox sidebar() {
        Button[] tombol = {beranda, tambahKandidat, lihatKandidat, tambahPemilih, lihatPemilih, rekap, sesi, logout};
        for (Button item : tombol) item.setMaxWidth(Double.MAX_VALUE);
        Region pengisi = new Region();
        VBox.setVgrow(pengisi, Priority.ALWAYS);
        VBox menu = new VBox(8, new Label("MENU"), beranda, tambahKandidat, lihatKandidat,
                tambahPemilih, lihatPemilih, rekap, new Label("SESI VOTING"), sesi, pengisi, logout);
        menu.setPadding(new Insets(16));
        menu.setPrefWidth(220);
        menu.setMinWidth(220);
        return menu;
    }

    /** Mengembalikan layout dashboard.
     * @return layout dashboard
     */
    public VBox getRoot() { return root; }
    /** Mengembalikan tombol beranda.
     * @return tombol beranda
     */
    public Button getBeranda() { return beranda; }
    /** Mengembalikan tombol tambah kandidat.
     * @return tombol tambah kandidat
     */
    public Button getTambahKandidat() { return tambahKandidat; }
    /** Mengembalikan tombol daftar kandidat.
     * @return tombol daftar kandidat
     */
    public Button getLihatKandidat() { return lihatKandidat; }
    /** Mengembalikan tombol tambah pemilih.
     * @return tombol tambah pemilih
     */
    public Button getTambahPemilih() { return tambahPemilih; }
    /** Mengembalikan tombol daftar pemilih.
     * @return tombol daftar pemilih
     */
    public Button getLihatPemilih() { return lihatPemilih; }
    /** Mengembalikan tombol rekapitulasi.
     * @return tombol rekapitulasi
     */
    public Button getRekap() { return rekap; }
    /** Mengembalikan tombol perubahan sesi.
     * @return tombol perubahan sesi
     */
    public Button getSesi() { return sesi; }
    /** Mengembalikan tombol logout.
     * @return tombol logout
     */
    public Button getLogout() { return logout; }

    /** Menampilkan status dan label tombol yang dikirim controller.
     * @param teksStatus teks status
     * @param teksTombol label tombol sesi
     */
    public void statusSesi(String teksStatus, String teksTombol) {
        status.setText("Sesi voting: " + teksStatus);
        status.setStyle("-fx-font-weight: bold;");
        sesi.setText(teksTombol);
    }

    /** Mengganti isi dashboard.
     * @param isi layout yang ditampilkan
     */
    public void tampilkan(Node isi) {
        VBox.setVgrow(isi, Priority.ALWAYS);
        konten.getChildren().setAll(isi);
    }

    /** Membuat halaman teks baca saja.
     * @param judul judul halaman
     * @param teks isi halaman
     */
    public void tampilkanTeks(String judul, String teks) {
        tampilkan(KomponenView.bagian(judul, KomponenView.area(teks)));
    }

    /** Menampilkan ringkasan yang telah dihitung controller/model.
     * @param nama nama admin
     * @param jumlahKandidat jumlah kandidat
     * @param jumlahPemilih jumlah pemilih
     * @param pengambilKode jumlah pengambil kode
     * @param statusSesi status sesi sebagai teks
     */
    public void tampilkanBeranda(String nama, int jumlahKandidat, int jumlahPemilih,
            int pengambilKode, String statusSesi) {
        GridPane grid = KomponenView.grid();
        KomponenView.baris(grid, 0, "Jumlah kandidat", new Label(": " + jumlahKandidat));
        KomponenView.baris(grid, 1, "Pemilih terdaftar", new Label(": " + jumlahPemilih));
        KomponenView.baris(grid, 2, "Sudah mengambil kode", new Label(": " + pengambilKode));
        KomponenView.baris(grid, 3, "Status sesi voting", new Label(": " + statusSesi));
        Label petunjuk = new Label("Gunakan menu di sebelah kiri untuk mengelola kandidat, pemilih, dan sesi voting.");
        petunjuk.setWrapText(true);
        tampilkan(KomponenView.bagian("Selamat datang, " + nama, grid, petunjuk));
    }
}
