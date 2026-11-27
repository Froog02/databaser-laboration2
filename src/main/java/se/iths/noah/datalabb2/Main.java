package se.iths.noah.datalabb2;

import java.time.LocalDate;

public class Main {
    static void main() {
        Avdelningar it = new Avdelningar("IT", "Stockholm");
        Avdelningar finans = new Avdelningar("Finans", "Gothenburg");

        Passerkort passerkort1 = new Passerkort("A001",
                LocalDate.of(2021, 4, 13),
                LocalDate.of(2023, 4, 13));

        Anställda noah = new Anställda(
                1,
                "Noah",
                "Kilian",
                "noah.kilian@gmail.com",
                LocalDate.of(2021, 4, 13),
                it,
                passerkort1
        );

        Anställda håkan = new Anställda(
                2,
                "Håkan",
                "Gelissman",
                "hakan.gleissman@gmail.com",
                LocalDate.of(2010, 8, 25),
                finans,
                null
        );

        noah.skrivUtInfo();
        håkan.skrivUtInfo();
    }
}
