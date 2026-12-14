package felulet;

import modell.Pontszam;
import szolgaltatas.Ranglista;
import szolgaltatas.PontRogzito;
import java.io.PrintStream;
import java.io.IOException;
import java.util.List;

final class RanglistaKepernyo {
    private final PrintStream ki;
    private final Ranglista ranglista;
    private final PontRogzito rogzito;

    RanglistaKepernyo(PrintStream ki, Ranglista ranglista, PontRogzito rogzito) {
        this.ki = ki;
        this.ranglista = ranglista;
        this.rogzito = rogzito;
    }

    void eredmenytRogzit(Pontszam pont) {
        try {
            rogzito.rogzit(pont);
            ki.println("Az eredmény mentése sikerült.");
        } catch (IOException hiba) {
            ki.println("Az eredményt nem sikerült elmenteni: " + hiba.getMessage());
        }
    }

    void megjelenit() {
        try {
            List<Pontszam> rendezett = ranglista.sorrend();
            if (rendezett.isEmpty()) {
                ki.println("Még nincs eredmény.");
                return;
            }
            ki.println("\n--- RANGLISTA ---");
            for (int hely = 0; hely < rendezett.size(); hely++) {
                Pontszam pont = rendezett.get(hely);
                ki.println((hely + 1) + ". " + pont.jatekosNev() + " (" + pont.harcosTipus()
                        + ") – " + pont.pont() + " pont");
            }
        } catch (IOException hiba) {
            ki.println("A ranglistát nem sikerült betölteni: " + hiba.getMessage());
        }
    }
}
