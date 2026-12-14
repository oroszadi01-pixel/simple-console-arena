package felulet;

import modell.Pontszam;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import szolgaltatas.HarcKezelo;
import szolgaltatas.Ranglista;
import tarolas.PontTar;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Random;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class KonzolMenuTest {
    @TempDir Path mappa;

    private String futtat(String bemenet, PontTar tar) {
        Random mindigPihen = new Random() {
            @Override
            public int nextInt(int hatar) { return 2; }
        };
        ByteArrayOutputStream kimenet = new ByteArrayOutputStream();
        KonzolMenu menu = new KonzolMenu(new Scanner(bemenet),
                new PrintStream(kimenet, true, StandardCharsets.UTF_8),
                new HarcKezelo(mindigPihen), new Ranglista(tar), tar);
        menu.indit();
        return kimenet.toString(StandardCharsets.UTF_8);
    }

    @Test
    void teljesMenetMentesEsUjrainditas() throws Exception {
        Path fajl = mappa.resolve("data/pontok.csv");
        PontTar tar = new PontTar(fajl);
        // Agresszív lovag 24-et sebez. Két találat között az ellenfél 10-et gyógyul.
        String tamadasok = "1\n".repeat(12 + 13 + 15);
        String naplo = futtat("2\n1\n1\nÁdi\n4\n2\n" + tamadasok + "2\n3\n", tar);
        assertTrue(naplo.contains("Még nincs eredmény."));
        assertTrue(naplo.contains("Harcstílus: Agresszív"));
        assertTrue(naplo.contains("Bajnok vagy!"));
        assertEquals(new Pontszam("Ádi", "Lovag", 1640), tar.betolt().get(0));
        assertTrue(futtat("2\n3\n", new PontTar(fajl)).contains("1. Ádi (Lovag)"));
    }
}
