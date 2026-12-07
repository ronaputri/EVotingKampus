package com.mycompany.evotingkampus.view;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

/** Mengelola jendela utama dan dialog tanpa aturan bisnis. */
public final class JendelaView {
    private final Stage stage;
    private Scene scene;

    /** Menyiapkan jendela aplikasi.
     * @param stage jendela utama JavaFX
     */
    public JendelaView(Stage stage) {
        this.stage = stage;
        stage.setTitle("E-Voting Organisasi Kampus");
        stage.setMinWidth(860);
        stage.setMinHeight(600);
    }

    /** Menampilkan halaman dengan ukuran jendela tetap.
     * @param root layout halaman
     */
    public void tampilkan(Parent root) {
        if (scene == null) {
            scene = new Scene(root, 980, 660);
            stage.setScene(scene);
            stage.show();
        } else {
            scene.setRoot(root);
        }
    }

    /** Menampilkan pesan keberhasilan.
     * @param pesan isi pesan
     */
    public void informasi(String pesan) { dialog(Alert.AlertType.INFORMATION, "Informasi", pesan).showAndWait(); }

    /** Menampilkan pesan kegagalan.
     * @param pesan isi pesan
     */
    public void kesalahan(String pesan) { dialog(Alert.AlertType.ERROR, "Peringatan", pesan).showAndWait(); }

    /** Meminta konfirmasi pengguna.
     * @param pesan pertanyaan konfirmasi
     * @return true jika pengguna menekan OK
     */
    public boolean konfirmasi(String pesan) {
        return dialog(Alert.AlertType.CONFIRMATION, "Konfirmasi", pesan)
                .showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private Alert dialog(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.initOwner(stage);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        return alert;
    }
}
