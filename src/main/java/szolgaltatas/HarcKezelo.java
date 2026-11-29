package szolgaltatas;

import modell.Harcos;

import java.util.Random;

/** Az ellenfelek létrehozása, véletlenszerű köre és a hullámpontok kezelése. */
public final class HarcKezelo {
    private final Random veletlen = new Random();

    public Harcos.Ellenfel ujEllenfel(int hullam) {
        return new Harcos.Ellenfel(hullam);
    }

    public String ellenfelKore(Harcos.Ellenfel ellenfel, Harcos jatekos) {
        int muvelet = veletlen.nextInt(3);
        if (muvelet == 1 && ellenfel.energia() >= 45) {
            try {
                int sebzes = ellenfel.kulonlegesTamadas(jatekos);
                ellenfel.korVege();
                return "[ELLENFÉL] Különleges támadás: " + sebzes + " ÉP sebzés.";
            } catch (Harcos.HarcMuveletKivetel nemHasznalhato) {
                // Ha még várakozik a képesség, az ellenfél egyszerűen alaptámad.
            }
        }
        if (muvelet == 2) {
            ellenfel.pihen();
            ellenfel.korVege();
            return "[ELLENFÉL] Az ellenfél pihen.";
        }
        int sebzes = ellenfel.alaptamadas(jatekos);
        ellenfel.korVege();
        return "[ELLENFÉL] Alaptámadás: " + sebzes + " ÉP sebzés.";
    }

    public int hullamPontja(int hullam, Harcos gyoztes) {
        return 100 * hullam + gyoztes.eletero();
    }

}
