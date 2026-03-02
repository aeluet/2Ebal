package com.azterketa;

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

    // Metodo hau HasieraController-etik deitzen da
    public void datuakKargatu(Erabiltzailea erabiltzailea) {
        mezuaLabel.setText("Kaixo, " + erabiltzailea.eskuratuDatuak() +  "! Ongi etorri panelera.");
    }

    @FXML
    private void itxiBotoiaSakatu(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Hasiera.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}