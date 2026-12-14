package modell.stilus;

public final class Kiegyensulyozott implements Harcstilus {
    @Override
    public String nev() { return "Kiegyensúlyozott"; }
    @Override
    public int tamadoSebzes(int sebzes) { return sebzes; }
    @Override
    public int kapottSebzes(int sebzes) { return sebzes; }
}
