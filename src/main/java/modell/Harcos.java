package modell;

/** A közös harcosadatok és a három választható harcos. */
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

    /** A képesség után kihagyandó saját körök száma. */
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

    /** Egy saját kör végén csökkenti a képesség várakozási idejét. */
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

    public interface Harcstilus {
        String nev();
        int tamadoSebzes(int sebzes);
        int kapottSebzes(int sebzes);
    }

    public static final class Kiegyensulyozott implements Harcstilus {
        public String nev() { return "Kiegyensúlyozott"; }
        public int tamadoSebzes(int sebzes) { return sebzes; }
        public int kapottSebzes(int sebzes) { return sebzes; }
    }

    public static final class Agressziv implements Harcstilus {
        public String nev() { return "Agresszív"; }
        public int tamadoSebzes(int sebzes) { return (int) (sebzes * 1.2); }
        public int kapottSebzes(int sebzes) { return (int) Math.ceil(sebzes * 1.15); }
    }

    public static final class Vedekezo implements Harcstilus {
        public String nev() { return "Védekező"; }
        public int tamadoSebzes(int sebzes) { return (int) (sebzes * 0.85); }
        public int kapottSebzes(int sebzes) { return (int) Math.ceil(sebzes * 0.75); }
    }

    public static final class Lovag extends Harcos {
        public Lovag(String nev) { super(nev, "Lovag", 180, 20, 12); }
        protected void kulonlegesHatas() { energiaVisszaad(5); }
        protected String kepesseg() { return "Pajzstörő csapás: erős ütés, 45 energia"; }
    }

    public static final class Varazslo extends Harcos {
        public Varazslo(String nev) { super(nev, "Varázsló", 165, 22, 15); }
        protected void kulonlegesHatas() { gyogyul(8); }
        protected int varakozoKorok() { return 1; }
        protected String kepesseg() { return "Tűzgömb: nagy sebzés és 8 ÉP gyógyítás, 45 energia"; }
    }

    public static final class Ijasz extends Harcos {
        public Ijasz(String nev) { super(nev, "Íjász", 175, 21, 10); }
        protected void kulonlegesHatas() { gyogyul(12); }
        protected String kepesseg() { return "Hármas lövés: sebzés és 12 ÉP gyógyítás, 45 energia"; }
    }

    /** Az ellenfél harcosként viselkedik, ezért ugyanazokat a műveleteket használhatja. */
    public static final class Ellenfel extends Harcos {
        public Ellenfel(int hullam) {
            super(ellenfelNev(hullam), "Ellenfél", 145 + hullam * 22, 13 + hullam * 2, 8);
        }

        private static String ellenfelNev(int hullam) {
            if (hullam < 1 || hullam > 3) throw new IllegalArgumentException("A hullám sorszáma 1 és 3 közé essen.");
            return new String[]{"Vándor Íjász", "Parázs Varázsló", "Aréna Bajnoka"}[hullam - 1];
        }

        protected void kulonlegesHatas() { }
        protected String kepesseg() { return "Erős támadás"; }
    }

    public static final class HarcMuveletKivetel extends Exception {
        public HarcMuveletKivetel(String uzenet) { super(uzenet); }
    }

    @Override
    public final String toString() {
        return nev + " (" + tipus + ") | ÉP " + eletero + "/" + maxEletero + " | Energia " + energia
                + "/100 | " + stilus.nev();
    }
}
