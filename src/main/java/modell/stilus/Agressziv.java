package modell.stilus;

public final class Agressziv implements Harcstilus {
    @Override
    public String nev() { return "Agresszív"; }
    @Override
    public int tamadoSebzes(int sebzes) { return (int) (sebzes * 1.2); }
    @Override
    public int kapottSebzes(int sebzes) { return (int) Math.ceil(sebzes * 1.15); }
}
