package modell;

public final class Ellenfel extends Harcos {
    public Ellenfel(int hullam) {
        super(ellenfelNev(hullam), "Ellenfél", 145 + hullam * 22, 13 + hullam * 2, 8);
    }

    private static String ellenfelNev(int hullam) {
        if (hullam < 1 || hullam > 3) throw new IllegalArgumentException("A hullám sorszáma 1 és 3 közé essen.");
        return new String[]{"Vándor Íjász", "Parázs Varázsló", "Aréna Bajnoka"}[hullam - 1];
    }

    @Override
    protected void kulonlegesHatas() { }
    @Override
    protected String kepesseg() { return "Erős támadás"; }
}
