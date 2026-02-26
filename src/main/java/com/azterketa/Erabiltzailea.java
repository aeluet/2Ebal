package com.azterketa;

public class Erabiltzailea {
    String izena;
    int adina;
    String posta;

    public Erabiltzailea(int adina, String izena, String posta) {
        this.adina = adina;
        this.izena = izena;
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

    // METODOAK:
    
}
