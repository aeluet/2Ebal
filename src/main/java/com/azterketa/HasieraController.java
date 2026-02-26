package com.azterketa;

import com.azterketa.Erabiltzailea;
import java.io.IOException;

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
    private void sartuBotoiaSakatu(ActionEvent event) {
        try {
            String izena = izenaTestua.getText();
            int adina = Integer.parseInt(adinaTestua.getText());
            String posta = postaTestua.getText();

            // Erabiltzailea objektua sortu
            Erabiltzailea erabiltzailea = new Erabiltzailea(adina, izena, posta);

            // Bigarren lehioa kargatu
            FXMLLoader loader = new FXMLLoader(getClass().getResource("panela.fxml"));
            Parent root = loader.load();

            // Datuak bigarren kontroladoreari pasatu
            PanelaController controller = loader.getController();
            controller.erabiltzaileaKargatu(erabiltzailea);

            // Eszena aldatu
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (IOException e) {
            System.err.println("Errorea Panela.fxml kargatzean: " + e.getMessage());
        }
    }
}