package szolgaltatas;

import modell.*;
import modell.stilus.Agressziv;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.Random;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;

class BajnoksagTest {
    private static HarcKezelo mindig(int muvelet) {
        return new HarcKezelo(new Random() {
            @Override
            public int nextInt(int hatar) { return muvelet; }
        });
    }

    static Stream<Harcos> harcosok() {
        return Stream.of(new Lovag("L"), new Varazslo("V"), new Ijasz("I"), new Ellenfel(1));
    }

    @ParameterizedTest
    @MethodSource("harcosok")
    void mindenHarcosBetartjaAKozosTamadasiSzabalyokat(Harcos harcos) throws HarcMuveletKivetel {
        Harcos celpont = new Lovag("Célpont");
        int eletero = celpont.eletero();
        int sebzes = harcos.kulonlegesTamadas(celpont);
        assertTrue(sebzes > 0);
        assertEquals(eletero - sebzes, celpont.eletero());
        int energia = harcos.energia();
        assertThrows(HarcMuveletKivetel.class, () -> harcos.kulonlegesTamadas(celpont));
        assertEquals(energia, harcos.energia());
        assertEquals(eletero - sebzes, celpont.eletero());
    }

    @Test
    void stilusvaltasEsSikertelenKulonlegesNemLeptetiAKort() throws HarcMuveletKivetel {
        Harcos jatekos = new Varazslo("Ádi");
        Bajnoksag menet = new Bajnoksag(jatekos, mindig(0));
        jatekos.harcstilustValt(new Agressziv());
        assertEquals(80, jatekos.energia());
        assertEquals(44, menet.kortJatszik(Akcio.KULONLEGES).sebzes());
        int elet = jatekos.eletero();
        assertThrows(HarcMuveletKivetel.class, () -> menet.kortJatszik(Akcio.KULONLEGES));
        assertEquals(elet, jatekos.eletero());
        menet.kortJatszik(Akcio.PIHENES);
        assertEquals(44, menet.kortJatszik(Akcio.KULONLEGES).sebzes());
    }

    @Test
    void haromHullamUtanEgyszerJarABajnokiJutalom() throws HarcMuveletKivetel {
        Bajnoksag menet = new Bajnoksag(new Lovag("Ádi"), mindig(2));
        for (int kor = 0; kor < 100 && !menet.vegetErt(); kor++) {
            menet.kortJatszik(Akcio.ALAPTAMADAS);
        }
        assertTrue(menet.vegetErt());
        assertEquals(3, menet.hullam());
        assertEquals(1640, menet.pont());
        assertThrows(IllegalStateException.class, () -> menet.kortJatszik(Akcio.ALAPTAMADAS));
    }

    @Test
    void veresegertNemJarHullamPont() throws HarcMuveletKivetel {
        Bajnoksag menet = new Bajnoksag(new Varazslo("Ádi"), mindig(0));
        for (int kor = 0; kor < 100 && !menet.vegetErt(); kor++) menet.kortJatszik(Akcio.PIHENES);
        assertTrue(menet.vegetErt());
        assertEquals(0, menet.pont());
    }
}
