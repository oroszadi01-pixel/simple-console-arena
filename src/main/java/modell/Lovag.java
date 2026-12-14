package modell;

public final class Lovag extends Harcos {
    public Lovag(String nev) { super(nev, "Lovag", 180, 20, 12); }
    @Override
    protected void kulonlegesHatas() { energiaVisszaad(5); }
    @Override
    protected String kepesseg() { return "Pajzstörő csapás: erős ütés, 45 energia"; }
}
