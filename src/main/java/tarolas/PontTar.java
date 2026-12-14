package tarolas;

import modell.Pontszam;
import szolgaltatas.PontOlvaso;
import szolgaltatas.PontRogzito;

import java.nio.file.NoSuchFileException;
import java.nio.file.StandardCopyOption;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class PontTar implements PontOlvaso, PontRogzito {
    private static final String FEJLEC = "jatekos;harcos;pont";
    private final Path fajlUt;

    public PontTar() {
        this(Path.of("data", "pontok.csv"));
    }

    public PontTar(Path fajlUt) {
        if (fajlUt == null) throw new IllegalArgumentException("A fájl útvonala nem hiányozhat.");
        this.fajlUt = fajlUt;
    }

    @Override
    public List<Pontszam> betolt() throws IOException {
        List<Pontszam> pontok = new ArrayList<>();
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
        } catch (NoSuchFileException hianyzik) {
            return List.of();
        }
        return pontok;
    }

    @Override
    public void rogzit(Pontszam eredmeny) throws IOException {
        List<Pontszam> pontok = new ArrayList<>(betolt());
        pontok.add(eredmeny);
        Path mappa = fajlUt.toAbsolutePath().getParent();
        Files.createDirectories(mappa);
        Path ideiglenes = Files.createTempFile(mappa, "pontok-", ".tmp");
        try {
            kiir(ideiglenes, pontok);
            Files.move(ideiglenes, fajlUt, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(ideiglenes);
        }
    }

    private void kiir(Path cel, List<Pontszam> pontok) throws IOException {
        try (BufferedWriter iro = Files.newBufferedWriter(cel, StandardCharsets.UTF_8)) {
            iro.write(FEJLEC);
            iro.newLine();
            for (Pontszam pont : pontok) {
                iro.write(pont.jatekosNev() + ";" + pont.harcosTipus() + ";" + pont.pont());
                iro.newLine();
            }
        }
    }

}
