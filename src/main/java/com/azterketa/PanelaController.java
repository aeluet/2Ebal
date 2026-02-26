package com.azterketa;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class PanelaController {

    @FXML
    private Label mezuaLabel;

    // Erabiltzailea datuak jaso
    public void erabiltzaileaKargatu(Erabiltzailea erabiltzailea) {
        // Datuak erakutsi
        mezuaLabel.setText(erabiltzailea.eskuratuDatuak());
    }

    @FXML
    private void itxiBotoiaSakatu(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("hasiera.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
        } catch (IOException e) {
            System.err.println("Errorea Hasiera.fxml kargatzean: " + e.getMessage());
        }
    }
}