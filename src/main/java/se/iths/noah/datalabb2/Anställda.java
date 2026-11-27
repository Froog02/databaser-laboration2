package se.iths.noah.datalabb2;

import java.time.LocalDate;

public class Anställda {
    private int anställdId;
    private String förnamn;
    private String efternamn;
    private String epost;
    private LocalDate doh;

    private Avdelningar avdelning;
    private Passerkort passerkort;


    public Anställda(int anställdId,
                     String förnamn,
                     String efternamn,
                     String epost,
                     LocalDate doh,
                     Avdelningar avdelning,
                     Passerkort passerkort) {
        this.anställdId = anställdId;
        this.förnamn = förnamn;
        this.efternamn = efternamn;
        this.epost = epost;
        this.doh = doh;
        this.avdelning = avdelning;
        this.passerkort = passerkort;
    }


    public void skrivUtInfo() {
        IO.println("Namn: " + förnamn + " " + efternamn);
        IO.println("Epost: " + epost);
        IO.println("Avdelning: " + avdelning.getAvdelningNamn());
        IO.println("Jobbat sedan: " + doh);

        if (passerkort != null) {
            IO.println("Passerkort: " + passerkort.getPasserkortNummer());
        } else {
            IO.println("Inget passerkort");
        }

        IO.println(".................................");
    }
}
