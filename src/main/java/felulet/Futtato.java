package felulet;

import modell.Harcos;
import szolgaltatas.HarcKezelo;
import tarolas.PontTar;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/** A magyar nyelvű konzolmenü és a játékosnak szóló üzenetek. */
public final class Futtato {
    private final Scanner beolvaso = new Scanner(System.in, StandardCharsets.UTF_8);
    private final HarcKezelo harcKezelo = new HarcKezelo();
    private final PontTar pontTar = new PontTar();
    private List<PontTar.Pontszam> ranglista = new ArrayList<>();
    private boolean ranglistaBetoltheto = true;

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        new Futtato().indit();
    }

    private void indit() {
        try {
            ranglista = pontTar.betolt();
        } catch (IOException hiba) {
            ranglistaBetoltheto = false;
            System.out.println("A ranglistát nem sikerült betölteni: " + hiba.getMessage());
        }

        System.out.println("=== KONZOL ARÉNA ===");
        boolean fut = true;
        while (fut) {
            System.out.println("\n1. Új bajnokság\n2. Ranglista\n3. Kilépés");
            switch (egeszSzamotKer("Választás: ", 1, 3)) {
                case 1 -> bajnoksagInditasa();
                case 2 -> ranglistaMegjelenitese();
                case 3 -> fut = false;
            }
        }
        System.out.println("Viszlát!");
    }

    private void bajnoksagInditasa() {
        Harcos jatekos = harcostValaszt();
        System.out.println("Képességed: " + jatekos.kepessegLeirasa());

        int pont = 0;
        boolean nyert = true;
        for (int hullam = 1; hullam <= 3 && jatekos.eletbenVan(); hullam++) {
            Harcos.Ellenfel ellenfel = harcKezelo.ujEllenfel(hullam);
            System.out.println("\n" + hullam + ". hullám: " + ellenfel.nev());
            while (jatekos.eletbenVan() && ellenfel.eletbenVan()) {
                System.out.println("\n" + jatekos + "\n" + ellenfel);
                System.out.println("1. Alaptámadás (+10 energia)\n2. Különleges képesség (45 energia)"
                        + "\n3. Pihenés (+25 energia, +10 ÉP)\n4. Harcstílus váltása");
                int muvelet = egeszSzamotKer("Művelet: ", 1, 4);
                if (muvelet == 4) {
                    jatekos.harcstilustValt(stilustValaszt());
                    System.out.println("Harcstílus: " + jatekos.harcstilusNeve() + ". Válassz újra műveletet.");
                    continue;
                }
                if (muvelet == 1) {
                    System.out.println("Sebzés: " + jatekos.alaptamadas(ellenfel) + " ÉP.");
                } else if (muvelet == 2) {
                    try {
                        System.out.println("Sebzés: " + jatekos.kulonlegesTamadas(ellenfel) + " ÉP.");
                    } catch (Harcos.HarcMuveletKivetel hiba) {
                        System.out.println(hiba.getMessage());
                        continue;
                    }
                } else {
                    jatekos.pihen();
                    System.out.println("Pihentél.");
                }
                if (ellenfel.eletbenVan()) {
                    System.out.println(harcKezelo.ellenfelKore(ellenfel, jatekos));
                }
                jatekos.korVege();
            }
            if (jatekos.eletbenVan()) {
                pont += harcKezelo.hullamPontja(hullam, jatekos);
                System.out.println("Legyőzted: " + ellenfel.nev());
                jatekos.gyogyul(35);
                jatekos.energiaVisszaad(30);
            } else {
                System.out.println("Vesztettél. A bajnokság véget ért.");
                nyert = false;
            }
        }
        if (nyert) {
            pont += 500;
            System.out.println("Bajnok vagy! Jutalom: 500 pont.");
        }
        System.out.println("Pontszám: " + pont);
        pontszamotMent(jatekos, pont);
    }

    private Harcos harcostValaszt() {
        System.out.println("1. Lovag (180 ÉP)\n2. Varázsló (165 ÉP)\n3. Íjász (175 ÉP)");
        int tipus = egeszSzamotKer("Harcos: ", 1, 3);
        while (true) {
            String nev = nevetKer();
            try {
                return switch (tipus) {
                    case 1 -> new Harcos.Lovag(nev);
                    case 2 -> new Harcos.Varazslo(nev);
                    default -> new Harcos.Ijasz(nev);
                };
            } catch (IllegalArgumentException hiba) {
                System.out.println(hiba.getMessage());
            }
        }
    }

    private String nevetKer() {
        System.out.print("Játékos neve: ");
        return beolvaso.nextLine().trim();
    }

    private Harcos.Harcstilus stilustValaszt() {
        System.out.println("1. Kiegyensúlyozott\n2. Agresszív (+20% sebzés, több kapott sebzés)"
                + "\n3. Védekező (kevesebb sebzés, kevesebb kapott sebzés)");
        return switch (egeszSzamotKer("Stílus: ", 1, 3)) {
            case 1 -> new Harcos.Kiegyensulyozott();
            case 2 -> new Harcos.Agressziv();
            default -> new Harcos.Vedekezo();
        };
    }

    private int egeszSzamotKer(String kerdes, int minimum, int maximum) {
        while (true) {
            System.out.print(kerdes);
            try {
                int szam = Integer.parseInt(beolvaso.nextLine().trim());
                if (szam >= minimum && szam <= maximum) return szam;
            } catch (NumberFormatException figyelmenKivul) {
                // Az egységes hibaüzenet a nem számot is kezeli.
            }
            System.out.println("Érvénytelen választás. " + minimum + " és " + maximum + " között válassz.");
        }
    }

    private void ranglistaMegjelenitese() {
        if (ranglista.isEmpty()) {
            System.out.println("Még nincs eredmény.");
            return;
        }
        List<PontTar.Pontszam> rendezett = new ArrayList<>(ranglista);
        rendezett.sort(Comparator.naturalOrder());
        System.out.println("\n--- RANGLISTA ---");
        for (int hely = 0; hely < rendezett.size(); hely++) {
            System.out.println((hely + 1) + ". " + rendezett.get(hely));
        }
    }

    private void pontszamotMent(Harcos jatekos, int pont) {
        if (!ranglistaBetoltheto) {
            System.out.println("Az eredményt nem mentettem, mert a korábbi ranglistát nem sikerült beolvasni.");
            return;
        }
        PontTar.Pontszam ujPont = new PontTar.Pontszam(jatekos.nev(), jatekos.tipus(), pont);
        ranglista.add(ujPont);
        try {
            pontTar.ment(ranglista);
            System.out.println("Az eredmény mentése sikerült.");
        } catch (IOException hiba) {
            ranglista.remove(ujPont);
            System.out.println("Az eredményt nem sikerült elmenteni: " + hiba.getMessage());
        }
    }
}
