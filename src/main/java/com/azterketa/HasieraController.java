package com.azterketa;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HasieraController extends Erabiltzailea{

    public HasieraController(String izena, int adina, String posta) {
        super(izena, adina, posta);
        //TODO Auto-generated constructor stub
    }

    @Override
    public String EskuratuDatuak() {
        // TODO Auto-generated method stub
        return super.EskuratuDatuak();
    }

    @FXML
    private TextField izena;
    private int adina;
    private String posta;

    @FXML
    private void sartuBotoiaSakatu(ActionEvent event) {
        try {
            String erabiltzailea = izena.getText();
            // Bigarren lehioa kargatu
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Panela.fxml"));
            Parent root = loader.load();

            // Datuak bigarren kontroladoreari pasatu
            PanelaController controller = loader.getController();
            controller.datuakKargatu(erabiltzailea, adina, posta);

            // Eszena aldatu
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}