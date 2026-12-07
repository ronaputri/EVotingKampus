package com.mycompany.evotingkampus;

import com.mycompany.evotingkampus.controller.AppController;
import com.mycompany.evotingkampus.model.VotingModel;
import com.mycompany.evotingkampus.view.JendelaView;
import javafx.application.Application;
import javafx.stage.Stage;

/** Merangkai komponen MVC pada awal aplikasi JavaFX. */
public final class EVotingApp extends Application {
    /** Konstruktor aplikasi yang digunakan JavaFX. */
    public EVotingApp() { }

    /** Menyiapkan model, jendela, dan controller.
     * @param stage jendela utama dari JavaFX
     */
    @Override public void start(Stage stage) {
        VotingModel model = VotingModel.denganDataAwal();
        JendelaView jendela = new JendelaView(stage);
        new AppController(model, jendela).mulai();
    }

    /** Memulai runtime JavaFX.
     * @param args argumen command line
     */
    public static void main(String[] args) { launch(args); }
}
