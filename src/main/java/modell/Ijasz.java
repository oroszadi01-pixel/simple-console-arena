package modell;

public final class Ijasz extends Harcos {
    public Ijasz(String nev) { super(nev, "Íjász", 175, 21, 10); }
    @Override
    protected void kulonlegesHatas() { gyogyul(12); }
    @Override
    protected String kepesseg() { return "Hármas lövés: sebzés és 12 ÉP gyógyítás, 45 energia"; }
}
