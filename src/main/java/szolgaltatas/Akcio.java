package szolgaltatas;

import modell.Harcos;
import modell.HarcMuveletKivetel;

public enum Akcio {
    ALAPTAMADAS, KULONLEGES, PIHENES;

    public int vegrehajt(Harcos szereplo, Harcos celpont) throws HarcMuveletKivetel {
        return switch (this) {
            case ALAPTAMADAS -> szereplo.alaptamadas(celpont);
            case KULONLEGES -> szereplo.kulonlegesTamadas(celpont);
            case PIHENES -> {
                szereplo.pihen();
                yield 0;
            }
        };
    }
}
