package se.iths.noah.datalabb2;

public class Avdelningar {
    private String avdelningNamn;
    private String avdelningPlats;

    public Avdelningar(String avdelningNamn, String avdelningPlats) {
        this.avdelningNamn = avdelningNamn;
        this.avdelningPlats = avdelningPlats;
    }

    public String getAvdelningNamn() {
        return avdelningNamn;
    }

    public String getAvdelningPlats() {
        return avdelningPlats;
    }

    public void getAvdelningInfo() {
        IO.println("Avdelning: " + avdelningNamn + " Plats: " + avdelningPlats);
    }
}
