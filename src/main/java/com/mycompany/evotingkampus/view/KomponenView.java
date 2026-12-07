package com.mycompany.evotingkampus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Komponen layout bersama agar bentuk layar konsisten. */
final class KomponenView {
    private KomponenView() { }

    static Label judul(String teks, int ukuran) {
        Label label = new Label(teks);
        label.setStyle("-fx-font-size: " + ukuran + "px; -fx-font-weight: bold;");
        return label;
    }

    static VBox bagian(String judul, Node... isi) {
        VBox box = new VBox(12, judul(judul, 16), new Separator());
        box.setPadding(new Insets(16));
        box.getChildren().addAll(isi);
        return box;
    }

    static GridPane grid() {
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(12);
        ColumnConstraints label = new ColumnConstraints();
        label.setMinWidth(110);
        ColumnConstraints isi = new ColumnConstraints();
        isi.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(label, isi);
        return grid;
    }

    static void baris(GridPane grid, int indeks, String label, Node isi) {
        if (isi instanceof Region region) region.setMaxWidth(Double.MAX_VALUE);
        grid.add(new Label(label), 0, indeks);
        grid.add(isi, 1, indeks);
    }

    static VBox root(String judul, Node kanan, Node isi) {
        Region pengisi = new Region();
        HBox.setHgrow(pengisi, Priority.ALWAYS);
        HBox header = new HBox(10, judul(judul, 18), pengisi, kanan);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(14, 20, 14, 20));
        VBox.setVgrow(isi, Priority.ALWAYS);
        return new VBox(header, new Separator(), isi);
    }

    static TextArea area(String teks) {
        TextArea area = new TextArea(teks);
        area.setEditable(false);
        area.setWrapText(true);
        VBox.setVgrow(area, Priority.ALWAYS);
        return area;
    }

    static HBox barisTombol(TextField input, Button tombol) {
        HBox.setHgrow(input, Priority.ALWAYS);
        return new HBox(10, input, tombol);
    }
}
