package felulet;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import modell.Harcos;
import szolgaltatas.HarcKezelo;

public final class Futtato {
    private final Scanner beolvaso = new Scanner(System.in, StandardCharsets.UTF_8);
    private final HarcKezelo harcKezelo = new HarcKezelo();

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        new Futtato().indit();
    }

    private void indit() {
        System.out.println("=== KONZOL ARÉNA – PROTOTÍPUS ===");
        while (true) {
            System.out.println("\n1. Új párbaj\n2. Kilépés");
            if (valaszt("Választás: ", 2) != 1) {
                System.out.println("Viszlát!");
                return;
            }
            parbaj();
        }
    }

    private void parbaj() {
        System.out.println("1. Lovag\n2. Varázsló\n3. Íjász");
        int tipus = valaszt("Harcos: ", 3);
        if (tipus == 0) {
            return;
        }
        Harcos jatekos = switch (tipus) {
            case 1 -> new Harcos.Lovag("Játékos");
            case 2 -> new Harcos.Varazslo("Játékos");
            default -> new Harcos.Ijasz("Játékos");
        };

        Harcos.Ellenfel ellenfel = harcKezelo.ujEllenfel(1);
        System.out.println("Ellenfél: " + ellenfel.nev());
        System.out.println("Képességed: " + jatekos.kepessegLeirasa());
        while (jatekos.eletbenVan() && ellenfel.eletbenVan()) {
            System.out.println("\n" + jatekos + "\n" + ellenfel);
            System.out.println("1. Alaptámadás\n2. Különleges képesség\n3. Pihenés");
            int muvelet = valaszt("Művelet: ", 3);
            if (muvelet == 0) {
                return;
            }
            try {
                switch (muvelet) {
                    case 1 -> System.out.println("Sebzés: " + jatekos.alaptamadas(ellenfel) + " ÉP.");
                    case 2 -> System.out.println("Sebzés: " + jatekos.kulonlegesTamadas(ellenfel) + " ÉP.");
                    case 3 -> {
                        jatekos.pihen();
                        System.out.println("Pihentél.");
                    }
                }
            } catch (Harcos.HarcMuveletKivetel hiba) {
                System.out.println(hiba.getMessage());
                continue;
            }

            if (ellenfel.eletbenVan()) {
                System.out.println(harcKezelo.ellenfelKore(ellenfel, jatekos));
            }
            jatekos.korVege();
        }
        System.out.println(jatekos.eletbenVan() ? "Megnyerted a párbajt!" : "Elvesztetted a párbajt.");
    }

    private int valaszt(String kerdes, int maximum) {
        while (true) {
            System.out.print(kerdes);
            if (!beolvaso.hasNextLine()) {
                return 0;
            }
            String sor = beolvaso.nextLine().trim();
            try {
                int szam = Integer.parseInt(sor);
                if (szam >= 1 && szam <= maximum) {
                    return szam;
                }
            } catch (NumberFormatException hibasBemenet) {
                // A tartományon kívüli számok és a szöveg ugyanazt a visszajelzést kapják.
            }
            System.out.println("Válassz 1 és " + maximum + " között.");
        }
    }
}
