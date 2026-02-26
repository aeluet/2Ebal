package com.azterketa;

public class Erabiltzailea {
    
    private String Izena;   
    private int Adina;
    private String Posta;

    public Erabiltzailea(String Izena, int Adina, String Posta){
        this.Izena = Izena;
        this.Adina = Adina;
        this.Posta = Posta;
    }

    public String getIzena() {
        return Izena;
    }

    public void setIzena(String izena) {
        Izena = izena;
    }

    public int getAdina() {
        return Adina;
    }

    public void setAdina(int adina) {
        Adina = adina;
    }

    public String getPosta() {
        return Posta;
    }

    public void setPosta(String posta) {
        Posta = posta;
    }
    
    public String EskuratuDatuak(){
        return "Izena: "+Izena+ " | Adina: "+Adina+
        " | Posta: "+Posta;
    }
}

