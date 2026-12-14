package szolgaltatas;

import modell.Pontszam;
import java.io.IOException;
import java.util.List;

public interface PontOlvaso {
    List<Pontszam> betolt() throws IOException;
}
