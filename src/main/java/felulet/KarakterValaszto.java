package felulet;

import modell.Harcos;
import modell.Ijasz;
import modell.Lovag;
import modell.Varazslo;
import modell.stilus.Agressziv;
import modell.stilus.Harcstilus;
import modell.stilus.Kiegyensulyozott;
import modell.stilus.Vedekezo;
import java.io.PrintStream;
import java.util.List;
import java.util.function.Function;

final class KarakterValaszto {
    private record Lehetoseg<T>(String felirat, T ertek) {}

    private static final List<Lehetoseg<Function<String, Harcos>>> HARCOSOK = List.of(
            new Lehetoseg<>("Lovag (180 ÉP)", Lovag::new),
            new Lehetoseg<>("Varázsló (165 ÉP)", Varazslo::new),
            new Lehetoseg<>("Íjász (175 ÉP)", Ijasz::new));

    private static final List<Lehetoseg<Harcstilus>> STILUSOK = List.of(
            new Lehetoseg<>("Kiegyensúlyozott", new Kiegyensulyozott()),
            new Lehetoseg<>("Agresszív (+20% sebzés, több kapott sebzés)", new Agressziv()),
            new Lehetoseg<>("Védekező (kevesebb sebzés, kevesebb kapott sebzés)", new Vedekezo()));

    private final KonzolBemenet bemenet;
    private final PrintStream ki;

    KarakterValaszto(KonzolBemenet bemenet, PrintStream ki) {
        this.bemenet = bemenet;
        this.ki = ki;
    }

    Harcos harcostValaszt() {
        Function<String, Harcos> letrehoz = valaszt("Harcos: ", HARCOSOK);
        while (true) {
            String nev = bemenet.szovegetKer("Játékos neve: ");
            try {
                return letrehoz.apply(nev);
            } catch (IllegalArgumentException hiba) {
                ki.println(hiba.getMessage());
            }
        }
    }

    Harcstilus stilustValaszt() {
        return valaszt("Stílus: ", STILUSOK);
    }

    private <T> T valaszt(String kerdes, List<Lehetoseg<T>> lehetosegek) {
        for (int i = 0; i < lehetosegek.size(); i++) {
            ki.println((i + 1) + ". " + lehetosegek.get(i).felirat());
        }
        int sorszam = bemenet.egeszSzamotKer(kerdes, 1, lehetosegek.size());
        return lehetosegek.get(sorszam - 1).ertek();
    }

}
