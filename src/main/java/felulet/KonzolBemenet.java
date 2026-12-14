package felulet;

import java.io.PrintStream;
import java.util.Scanner;

final class KonzolBemenet {
    private final Scanner beolvaso;
    private final PrintStream ki;

    KonzolBemenet(Scanner beolvaso, PrintStream ki) {
        this.beolvaso = beolvaso;
        this.ki = ki;
    }

    String szovegetKer(String kerdes) {
        ki.print(kerdes);
        return beolvaso.nextLine().trim();
    }

    int egeszSzamotKer(String kerdes, int minimum, int maximum) {
        while (true) {
            try {
                int szam = Integer.parseInt(szovegetKer(kerdes));
                if (szam >= minimum && szam <= maximum) return szam;
            } catch (NumberFormatException figyelmenKivul) {
                // Az egységes hibaüzenet a nem számot is kezeli.
            }
            ki.println("Érvénytelen választás. " + minimum + " és " + maximum + " között válassz.");
        }
    }

}
