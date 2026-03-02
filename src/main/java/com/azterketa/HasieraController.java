package com.azterketa;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HasieraController {

    @FXML
    private TextField izenaField;

    @FXML
    private TextField adinaField;

    @FXML
    private TextField postaField;

    @FXML
    private void sartuBotoiaSakatu(ActionEvent event) {
        try {
            String izena = izenaField.getText();
            String adina = adinaField.getText();
            String posta = postaField.getText();

            Erabiltzailea erabiltzailea = new Erabiltzailea(izena, Integer.parseInt(adina), posta);


            // Bigarren lehioa kargatu
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Panela.fxml"));
            Parent root = loader.load();

            // Datuak bigarren kontroladoreari pasatu
            PanelaController controller = loader.getController();
            controller.datuakKargatu(erabiltzailea);

            // Eszena aldatu
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}