package modell;

public record Pontszam(String jatekosNev, String harcosTipus, int pont)
        implements Comparable<Pontszam> {
    public Pontszam {
        if (jatekosNev == null || jatekosNev.isBlank() || jatekosNev.contains(";")) {
            throw new IllegalArgumentException("Hibás játékosnév.");
        }
        if (harcosTipus == null || harcosTipus.isBlank()) {
            throw new IllegalArgumentException("Hibás harcostípus.");
        }
        if (pont < 0) throw new IllegalArgumentException("A pontszám nem lehet negatív.");
        jatekosNev = jatekosNev.trim();
        harcosTipus = harcosTipus.trim();
    }

    @Override
    public int compareTo(Pontszam masik) {
        int pontSorrend = Integer.compare(masik.pont, pont);
        return pontSorrend != 0 ? pontSorrend
                : jatekosNev.compareToIgnoreCase(masik.jatekosNev);
    }
}
