package modell;

public final class Varazslo extends Harcos {
    public Varazslo(String nev) { super(nev, "Varázsló", 165, 22, 15); }
    @Override
    protected void kulonlegesHatas() { gyogyul(8); }
    @Override
    protected int varakozoKorok() { return 1; }
    @Override
    protected String kepesseg() { return "Tűzgömb: nagy sebzés és 8 ÉP gyógyítás, 45 energia"; }
}
