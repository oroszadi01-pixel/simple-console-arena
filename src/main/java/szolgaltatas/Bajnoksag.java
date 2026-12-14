package szolgaltatas;

import modell.Ellenfel;
import modell.Harcos;
import modell.HarcMuveletKivetel;
import java.util.Optional;

public final class Bajnoksag {
    private static final int HULLAMOK = 3;
    private final Harcos jatekos;
    private final HarcKezelo harc;
    private int hullam = 1;
    private Harcos ellenfel = new Ellenfel(hullam);
    private int pont;

    public Bajnoksag(Harcos jatekos, HarcKezelo harc) {
        this.jatekos = jatekos;
        this.harc = harc;
    }

    public record Kor(int sebzes, Optional<HarcKezelo.Valasz> valasz) {}

    public Kor kortJatszik(Akcio akcio) throws HarcMuveletKivetel {
        if (vegetErt()) throw new IllegalStateException("A bajnokság véget ért.");
        int sebzes = akcio.vegrehajt(jatekos, ellenfel);
        Optional<HarcKezelo.Valasz> valasz = ellenfel.eletbenVan()
                ? Optional.of(harc.ellenfelKore(ellenfel, jatekos))
                : Optional.empty();
        jatekos.korVege();
        if (!ellenfel.eletbenVan()) {
            pont += 100 * hullam + jatekos.eletero();
            jatekos.gyogyul(35);
            jatekos.energiaVisszaad(30);
            if (hullam == HULLAMOK) {
                pont += 500;
            } else {
                ellenfel = new Ellenfel(++hullam);
            }
        }
        return new Kor(sebzes, valasz);
    }

    public boolean vegetErt() { return !jatekos.eletbenVan() || !ellenfel.eletbenVan(); }
    public Harcos ellenfel() { return ellenfel; }
    public int hullam() { return hullam; }
    public int pont() { return pont; }
}
