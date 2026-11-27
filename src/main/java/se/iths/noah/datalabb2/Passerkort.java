package se.iths.noah.datalabb2;

import java.time.LocalDate;

public class Passerkort {
    private String passerkortNummer;
    private LocalDate utfärdandedatum;
    private LocalDate giltigTill;

    public Passerkort(String passerkortNummer, LocalDate utfärdandedatum, LocalDate giltigTill) {
        this.passerkortNummer = passerkortNummer;
        this.utfärdandedatum = utfärdandedatum;
        this.giltigTill = giltigTill;
    }

    public String getPasserkortInfo() {
        return passerkortNummer + " "
                + utfärdandedatum + " "
                + giltigTill;
    }

    public String getPasserkortNummer() {
        return passerkortNummer;
    }
}
