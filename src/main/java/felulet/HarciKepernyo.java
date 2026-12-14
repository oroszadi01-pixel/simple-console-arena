package felulet;

import modell.Harcos;
import modell.HarcMuveletKivetel;
import modell.Pontszam;
import szolgaltatas.Akcio;
import szolgaltatas.Bajnoksag;
import szolgaltatas.HarcKezelo;
import java.io.PrintStream;

final class HarciKepernyo {
    private final KonzolBemenet bemenet;
    private final PrintStream ki;
    private final HarcKezelo harc;
    private final KarakterValaszto valaszto;

    HarciKepernyo(KonzolBemenet bemenet, PrintStream ki, HarcKezelo harc) {
        this.bemenet = bemenet;
        this.ki = ki;
        this.harc = harc;
        this.valaszto = new KarakterValaszto(bemenet, ki);
    }

    Pontszam lejatszik() {
        Harcos jatekos = valaszto.harcostValaszt();
        Bajnoksag menet = new Bajnoksag(jatekos, harc);
        ki.println("Képességed: " + jatekos.kepessegLeirasa());
        int kijelzettHullam = 0;
        while (!menet.vegetErt()) {
            Harcos ellenfel = menet.ellenfel();
            if (menet.hullam() != kijelzettHullam) {
                kijelzettHullam = menet.hullam();
                ki.println("\n" + kijelzettHullam + ". hullám: " + ellenfel.nev());
            }
            ki.println("\n" + allapot(jatekos) + "\n" + allapot(ellenfel));
            ki.println("1. Alaptámadás (+10 energia)\n2. Különleges képesség (45 energia)"
                    + "\n3. Pihenés (+25 energia, +10 ÉP)\n4. Harcstílus váltása");
            int valasztas = bemenet.egeszSzamotKer("Művelet: ", 1, 4);
            if (valasztas == 4) {
                jatekos.harcstilustValt(valaszto.stilustValaszt());
                ki.println("Harcstílus: " + jatekos.harcstilusNeve() + ". Válassz újra műveletet.");
                continue;
            }
            Akcio akcio = switch (valasztas) {
                case 1 -> Akcio.ALAPTAMADAS;
                case 2 -> Akcio.KULONLEGES;
                default -> Akcio.PIHENES;
            };
            try {
                Bajnoksag.Kor kor = menet.kortJatszik(akcio);
                ki.println(akcio == Akcio.PIHENES ? "Pihentél." : "Sebzés: " + kor.sebzes() + " ÉP.");
                kor.valasz().ifPresent(this::ellenfelLepesetKiir);
                if (!ellenfel.eletbenVan()) ki.println("Legyőzted: " + ellenfel.nev());
            } catch (HarcMuveletKivetel hiba) {
                ki.println(hiba.getMessage());
            }
        }
        ki.println(jatekos.eletbenVan() ? "Bajnok vagy! Jutalom: 500 pont."
                : "Vesztettél. A bajnokság véget ért.");
        ki.println("Pontszám: " + menet.pont());
        return new Pontszam(jatekos.nev(), jatekos.tipus(), menet.pont());
    }

    private String allapot(Harcos harcos) {
        return harcos.nev() + " (" + harcos.tipus() + ") | ÉP " + harcos.eletero() + "/" + harcos.maxEletero()
                + " | Energia " + harcos.energia() + "/100 | " + harcos.harcstilusNeve();
    }

    private void ellenfelLepesetKiir(HarcKezelo.Valasz valasz) {
        String uzenet = switch (valasz.akcio()) {
            case PIHENES -> "Az ellenfél pihen.";
            case ALAPTAMADAS -> "Alaptámadás: " + valasz.sebzes() + " ÉP sebzés.";
            case KULONLEGES -> "Különleges támadás: " + valasz.sebzes() + " ÉP sebzés.";
        };
        ki.println("[ELLENFÉL] " + uzenet);
    }

}
