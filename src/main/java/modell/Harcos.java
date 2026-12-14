package modell;

import modell.stilus.Harcstilus;
import modell.stilus.Kiegyensulyozott;

public abstract class Harcos {
    private final String nev;
    private final String tipus;
    private final int maxEletero;
    private final int alapSebzes;
    private final int kepessegHatasa;
    private int eletero;
    private int energia = 80;
    private int kepessegVarakozas;
    private Harcstilus stilus = new Kiegyensulyozott();

    protected Harcos(String nev, String tipus, int maxEletero, int alapSebzes, int kepessegHatasa) {
        if (nev == null || nev.isBlank() || nev.length() > 30 || nev.contains(";")) {
            throw new IllegalArgumentException("A név 1–30 karakter legyen, pontosvessző nélkül.");
        }
        if (maxEletero <= 0 || alapSebzes <= 0 || kepessegHatasa < 0) {
            throw new IllegalArgumentException("A harcos értékei legyenek érvényesek.");
        }
        this.nev = nev.trim();
        this.tipus = tipus;
        this.maxEletero = maxEletero;
        this.eletero = maxEletero;
        this.alapSebzes = alapSebzes;
        this.kepessegHatasa = kepessegHatasa;
    }

    public final int alaptamadas(Harcos celpont) {
        celpontEllenoriz(celpont);
        energiaVisszaad(10);
        int sebzes = stilus.tamadoSebzes(alapSebzes);
        celpont.sebzodik(sebzes);
        return sebzes;
    }

    public final int kulonlegesTamadas(Harcos celpont) throws HarcMuveletKivetel {
        celpontEllenoriz(celpont);
        if (kepessegVarakozas > 0) {
            throw new HarcMuveletKivetel("A képesség még " + kepessegVarakozas + " saját körig várakozik.");
        }
        if (energia < 45) {
            throw new HarcMuveletKivetel("Nincs elég energiád. Még " + (45 - energia) + " energia szükséges.");
        }
        energia -= 45;
        kepessegVarakozas = varakozoKorok() + 1;
        int sebzes = stilus.tamadoSebzes(alapSebzes + kepessegHatasa);
        celpont.sebzodik(sebzes);
        kulonlegesHatas();
        return sebzes;
    }

    private void celpontEllenoriz(Harcos celpont) {
        if (!eletbenVan()) throw new IllegalStateException("A harcképtelen harcos már nem léphet.");
        if (celpont == null || !celpont.eletbenVan()) {
            throw new IllegalArgumentException("A célpont nem lehet hiányzó vagy harcképtelen.");
        }
    }

    protected abstract void kulonlegesHatas();
    protected abstract String kepesseg();

    protected int varakozoKorok() { return 2; }

    private void sebzodik(int sebzes) {
        eletero = Math.max(0, eletero - stilus.kapottSebzes(sebzes));
    }

    public final void pihen() {
        energiaVisszaad(25);
        gyogyul(10);
    }

    public final void gyogyul(int mennyiseg) {
        if (mennyiseg > 0) eletero = Math.min(maxEletero, eletero + mennyiseg);
    }

    public final void energiaVisszaad(int mennyiseg) {
        if (mennyiseg > 0) energia = Math.min(100, energia + mennyiseg);
    }

    public final void korVege() {
        if (kepessegVarakozas > 0) kepessegVarakozas--;
    }

    public final void harcstilustValt(Harcstilus ujStilus) {
        if (ujStilus == null) throw new IllegalArgumentException("A harcstílus nem hiányozhat.");
        stilus = ujStilus;
    }

    public final String nev() { return nev; }
    public final String tipus() { return tipus; }
    public final int eletero() { return eletero; }
    public final int energia() { return energia; }
    public final boolean eletbenVan() { return eletero > 0; }
    public final String kepessegLeirasa() { return kepesseg(); }
    public final String harcstilusNeve() { return stilus.nev(); }

    public final int maxEletero() { return maxEletero; }
}
