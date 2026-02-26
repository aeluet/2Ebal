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
    private TextField izenaTestua;
    @FXML
    private TextField adinaTestua;
    @FXML
    private TextField postaTestua;


    @FXML
    void sartuBotoiaSakatu(ActionEvent event) {
        try {
            String izena = izenaTestua.getText();
            String adina = adinaTestua.getText();
            String posta = postaTestua.getText();
            Erabiltzailea erabiltzailea = new Erabiltzailea(izena, posta, Integer.parseInt(adina)); 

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

