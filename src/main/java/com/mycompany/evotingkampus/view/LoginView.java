package com.mycompany.evotingkampus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Tampilan login admin dan pemilih. */
public final class LoginView {
    private final TextField id = new TextField();
    private final PasswordField password = new PasswordField();
    private final Button admin = new Button("Login Admin");
    private final Button pemilih = new Button("Login Pemilih");
    private final VBox root;

    /** Membuat form login. */
    public LoginView() {
        id.setPromptText("admin atau NPM");
        password.setPromptText("Password");
        GridPane form = KomponenView.grid();
        KomponenView.baris(form, 0, "ID / NPM", id);
        KomponenView.baris(form, 1, "Password", password);
        for (Button tombol : new Button[]{admin, pemilih}) {
            tombol.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(tombol, Priority.ALWAYS);
        }
        VBox panel = new VBox(16, KomponenView.judul("E-VOTING", 26),
                new Label("Pemilihan Ketua Organisasi Kampus"), form, new HBox(12, admin, pemilih));
        panel.setAlignment(Pos.CENTER);
        panel.setMaxWidth(420);
        root = new VBox(panel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
    }

    /** Mengembalikan layout login.
     * @return layout login
     */
    public VBox getRoot() { return root; }
    /** Mengembalikan ID atau NPM dari form.
     * @return ID atau NPM dari form
     */
    public String getId() { return id.getText(); }
    /** Mengembalikan password dari form.
     * @return password dari form
     */
    public String getPassword() { return password.getText(); }
    /** Mengembalikan tombol login admin.
     * @return tombol login admin
     */
    public Button getAdmin() { return admin; }
    /** Mengembalikan tombol login pemilih.
     * @return tombol login pemilih
     */
    public Button getPemilih() { return pemilih; }
}
