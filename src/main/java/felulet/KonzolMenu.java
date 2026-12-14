package felulet;

import szolgaltatas.HarcKezelo;
import szolgaltatas.PontRogzito;
import szolgaltatas.Ranglista;
import java.io.PrintStream;
import java.util.Scanner;

public final class KonzolMenu {
    private final PrintStream ki;
    private final KonzolBemenet bemenet;
    private final HarciKepernyo harciKepernyo;
    private final RanglistaKepernyo ranglistaKepernyo;

    public KonzolMenu(Scanner beolvaso, PrintStream ki, HarcKezelo harc,
                      Ranglista ranglista, PontRogzito rogzito) {
        this.ki = ki;
        this.bemenet = new KonzolBemenet(beolvaso, ki);
        this.harciKepernyo = new HarciKepernyo(bemenet, ki, harc);
        this.ranglistaKepernyo = new RanglistaKepernyo(ki, ranglista, rogzito);
    }

    public void indit() {
        ki.println("=== KONZOL ARÉNA ===");
        boolean fut = true;
        while (fut) {
            ki.println("\n1. Új bajnokság\n2. Ranglista\n3. Kilépés");
            switch (bemenet.egeszSzamotKer("Választás: ", 1, 3)) {
                case 1 -> ranglistaKepernyo.eredmenytRogzit(harciKepernyo.lejatszik());
                case 2 -> ranglistaKepernyo.megjelenit();
                case 3 -> fut = false;
            }
        }
        ki.println("Viszlát!");
    }

}
