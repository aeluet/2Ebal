package com.azterketa;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class PanelaController extends Erabiltzailea {

    public PanelaController(String izena, int adina, String posta) {
        super(izena, adina, posta);
        //TODO Auto-generated constructor stub
    }
    @FXML
    private Label mezuaLabel;

    // Metodo hau HasieraController-etik deitzen da
    @FXML
    public void datuakKargatu(String izena, int adina, String posta) {
        mezuaLabel.setText("Kaixo, " + izena + adina + posta+ "! Ongi etorri panelera.");
    }
    
    @FXML
  public String EskuratuDatuak() {
        // TODO Auto-generated method stub
        return super.EskuratuDatuak();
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