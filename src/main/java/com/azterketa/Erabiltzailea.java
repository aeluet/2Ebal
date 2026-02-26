package com.azterketa;

public class Erabiltzailea {
    private String izena;
    private String posta;
    private int adina;

    public Erabiltzailea(String izena, String posta, int adina) {
        this.izena = izena;
        this.posta = posta;
        this.adina = adina;
    }

    public String getIzena() {
        return izena;
    }

    public void setIzena(String izena) {
        this.izena = izena;
    }

    public String getPosta() {
        return posta;
    }

    public void setPosta(String posta) {
        this.posta = posta;
    }

    public int getAdina() {
        return adina;
    }

    public void setAdina(int adina) {
        this.adina = adina;
    }

    public String eskuratuDatuak() {
        return izena +", Erabiltzailea( adina: " + adina + ", posta: " + posta + ")";
    }
}
