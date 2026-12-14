package szolgaltatas;

import modell.Pontszam;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Ranglista {
    private final PontOlvaso olvaso;

    public Ranglista(PontOlvaso olvaso) {
        this.olvaso = olvaso;
    }

    public List<Pontszam> sorrend() throws IOException {
        List<Pontszam> rendezett = new ArrayList<>(olvaso.betolt());
        rendezett.sort(Comparator.naturalOrder());
        return rendezett;
    }
}
