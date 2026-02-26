package com.azterketa;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ErabiltzaileaController {

    private String izena;
    private int adina;
    private String posta;
    @FXML
    private TextField izenaField;
    @FXML
    private TextField adinaField;
    @FXML
    private TextField postaField;

    public ErabiltzaileaController(String izena, int adina, String posta) {
        this.izena = izena;
        this.adina = adina;
        this.posta = posta;
    }
    public String getIzena() {
        return izena;
    }
    public void setIzena(String izena) {
        this.izena = izena;
    }
    public int getAdina() {
        return adina;
    }
    public void setAdina(int adina) {
        this.adina = adina;
    }
    public String getPosta() {
        return posta;
    }
    public void setPosta(String posta) {
        this.posta = posta;
    }
    public void eskuratzenDatuak() {
        izena = izenaField.getText();
        adina = Integer.parseInt(adinaField.getText());
        posta = postaField.getText();
    }
   
}
