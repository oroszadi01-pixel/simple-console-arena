package tarolas;

import modell.Pontszam;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import szolgaltatas.Ranglista;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PontTarTest {
    @TempDir Path mappa;
    private final Pontszam anna = new Pontszam("Anna", "Íjász", 300);
    private final Pontszam adi = new Pontszam("Ádi", "Lovag", 420);

    @Test
    void regiCsvEsUjEredmenyEgyuttBetoltheto() throws IOException {
        Path fajl = mappa.resolve("pontok.csv");
        Files.writeString(fajl, "jatekos;harcos;pont\nAnna;Íjász;300\nhibás;sor\n");
        PontTar tar = new PontTar(fajl);
        tar.rogzit(adi);
        assertEquals(List.of(anna, adi), new PontTar(fajl).betolt());
    }

    @Test
    void elsoMentesLetrehozzaAMappatEsAFajlt() throws IOException {
        Path fajl = mappa.resolve("data/pontok.csv");
        PontTar tar = new PontTar(fajl);
        assertTrue(tar.betolt().isEmpty());
        tar.rogzit(anna);
        assertEquals(List.of(anna), tar.betolt());
    }

    @Test
    void olvasasiHibaEsetenNemCsereliLeACelt() throws IOException {
        Path hibasCel = Files.createDirectory(mappa.resolve("pontok.csv"));
        assertThrows(IOException.class, () -> new PontTar(hibasCel).rogzit(anna));
        assertTrue(Files.isDirectory(hibasCel));
    }

    @Test
    void rangsorFajlNelkulIsMukodik() throws IOException {
        Ranglista ranglista = new Ranglista(() -> List.of(anna, adi));
        assertEquals(List.of(adi, anna), ranglista.sorrend());
    }
}
