package felulet;

import szolgaltatas.HarcKezelo;
import szolgaltatas.Ranglista;
import tarolas.PontTar;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public final class Futtato {
    public static void main(String[] args) {
        PontTar csv = new PontTar();
        KonzolMenu menu = new KonzolMenu(new Scanner(System.in, StandardCharsets.UTF_8),
                new PrintStream(System.out, true, StandardCharsets.UTF_8),
                new HarcKezelo(new Random()), new Ranglista(csv), csv);
        menu.indit();
    }
}
