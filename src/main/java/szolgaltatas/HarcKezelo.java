package szolgaltatas;

import modell.Harcos;
import modell.HarcMuveletKivetel;
import java.util.Random;

public final class HarcKezelo {
    private final Random veletlen;

    public HarcKezelo(Random veletlen) {
        this.veletlen = veletlen;
    }

    public record Valasz(Akcio akcio, int sebzes) {}

    public Valasz ellenfelKore(Harcos ellenfel, Harcos jatekos) {
        Akcio akcio = switch (veletlen.nextInt(3)) {
            case 1 -> Akcio.KULONLEGES;
            case 2 -> Akcio.PIHENES;
            default -> Akcio.ALAPTAMADAS;
        };
        int sebzes;
        try {
            sebzes = akcio.vegrehajt(ellenfel, jatekos);
        } catch (HarcMuveletKivetel nemHasznalhato) {
            akcio = Akcio.ALAPTAMADAS;
            sebzes = ellenfel.alaptamadas(jatekos);
        }
        ellenfel.korVege();
        return new Valasz(akcio, sebzes);
    }
}
