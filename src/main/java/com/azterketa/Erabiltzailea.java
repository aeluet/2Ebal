package com.azterketa;

public class Erabiltzailea {
    private String izena;
    private int adina;
    private String posta;

    public Erabiltzailea(String izena, int adina, String posta) {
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

    public String EskuratuDatuak() {
        return "Erabiltzailea [izena=" + izena + ", adina=" + adina + ", posta=" + posta + "]";
    }

}
