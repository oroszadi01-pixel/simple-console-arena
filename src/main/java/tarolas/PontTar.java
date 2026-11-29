package tarolas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** UTF-8-as ranglista beolvasása és mentése pontosvesszős CSV-fájlba. */
public final class PontTar {
    private static final String FEJLEC = "jatekos;harcos;pont";
    private final Path fajlUt;

    public PontTar() {
        this(Path.of("data", "pontok.csv"));
    }

    public PontTar(Path fajlUt) {
        if (fajlUt == null) throw new IllegalArgumentException("A fájl útvonala nem hiányozhat.");
        this.fajlUt = fajlUt;
    }

    public List<Pontszam> betolt() throws IOException {
        List<Pontszam> pontok = new ArrayList<>();
        if (!Files.exists(fajlUt)) return pontok;
        try (BufferedReader olvaso = Files.newBufferedReader(fajlUt, StandardCharsets.UTF_8)) {
            String sor;
            while ((sor = olvaso.readLine()) != null) {
                String[] mezok = sor.split(";", -1);
                if (sor.equalsIgnoreCase(FEJLEC) || mezok.length != 3) continue;
                try {
                    pontok.add(new Pontszam(mezok[0], mezok[1], Integer.parseInt(mezok[2])));
                } catch (IllegalArgumentException hibasSor) {
                    // A hibás sort kihagyjuk, a többi eredmény megmarad.
                }
            }
        }
        return pontok;
    }

    public void ment(List<Pontszam> pontok) throws IOException {
        Path mappa = fajlUt.getParent();
        if (mappa != null) Files.createDirectories(mappa);
        try (BufferedWriter iro = Files.newBufferedWriter(fajlUt, StandardCharsets.UTF_8)) {
            iro.write(FEJLEC);
            iro.newLine();
            for (Pontszam pont : pontok) {
                iro.write(pont.jatekosNev() + ";" + pont.harcosTipus() + ";" + pont.pont());
                iro.newLine();
            }
        }
    }

    /** Egy játékos egy menetben elért eredménye; természetes sorrendje a pontszám szerinti. */
    public record Pontszam(String jatekosNev, String harcosTipus, int pont)
            implements Comparable<Pontszam> {
        public Pontszam {
            if (jatekosNev == null || jatekosNev.isBlank() || jatekosNev.contains(";")) {
                throw new IllegalArgumentException("Hibás játékosnév.");
            }
            if (harcosTipus == null || harcosTipus.isBlank()) {
                throw new IllegalArgumentException("Hibás harcostípus.");
            }
            if (pont < 0) throw new IllegalArgumentException("A pontszám nem lehet negatív.");
            jatekosNev = jatekosNev.trim();
            harcosTipus = harcosTipus.trim();
        }

        @Override
        public int compareTo(Pontszam masik) {
            int pontSorrend = Integer.compare(masik.pont, pont);
            return pontSorrend != 0 ? pontSorrend
                    : jatekosNev.compareToIgnoreCase(masik.jatekosNev);
        }

        @Override
        public String toString() {
            return jatekosNev + " (" + harcosTipus + ") – " + pont + " pont";
        }
    }
}
