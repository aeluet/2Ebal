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
    public Label mezuaLabel;
    public Label adinaLabel;
    public Label postaLabel;

    // Metodo hau HasieraController-etik deitzen da
    public void datuakKargatu(String erabiltzailea, String adina, String posta) {
        mezuaLabel.setText("Kaixo, " + erabiltzailea + "! Ongi etorri panelera.");
        adinaLabel.setText("Adina: " + adina );
        postaLabel.setText("Posta: " + posta );
    }

    @FXML
    private void itxiBotoiaSakatu(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("hasiera.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}