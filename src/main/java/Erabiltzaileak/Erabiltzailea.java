package Erabiltzaileak;

public class Erabiltzailea {
    public String izena;
    public int adina;
    public String posta;  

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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Erabiltzailea{");
        sb.append("izena=").append(izena);
        sb.append(", adina=").append(adina);
        sb.append(", posta=").append(posta);
        sb.append('}');
        return sb.toString();
    }

}
