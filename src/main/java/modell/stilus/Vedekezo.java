package modell.stilus;

public final class Vedekezo implements Harcstilus {
    @Override
    public String nev() { return "Védekező"; }
    @Override
    public int tamadoSebzes(int sebzes) { return (int) (sebzes * 0.85); }
    @Override
    public int kapottSebzes(int sebzes) { return (int) Math.ceil(sebzes * 0.75); }
}
