# Osztálydiagram

```mermaid
classDiagram
    class Futtato {
      -Scanner beolvaso
      -HarcKezelo harcKezelo
      -PontTar pontTar
      -List~PontTar.Pontszam~ ranglista
      -boolean ranglistaBetoltheto
      +main(String[]) void
      -indit() void
      -bajnoksagInditasa() void
      -harcostValaszt() Harcos
      -nevetKer() String
      -stilustValaszt() Harcstilus
      -egeszSzamotKer(String, int, int) int
      -ranglistaMegjelenitese() void
      -pontszamotMent(Harcos, int) void
    }
    class Harcos {
      <<abstract>>
      -String nev
      -String tipus
      -int maxEletero
      -int alapSebzes
      -int kepessegHatasa
      -int eletero
      -int energia
      -int kepessegVarakozas
      -Harcstilus stilus
      +alaptamadas(Harcos) int
      +kulonlegesTamadas(Harcos) int
      #kulonlegesHatas()* void
      #kepesseg()* String
      #varakozoKorok() int
      -sebzodik(int) void
      +pihen() void
      +gyogyul(int) void
      +energiaVisszaad(int) void
      +korVege() void
      +harcstilustValt(Harcstilus) void
      +nev() String
      +tipus() String
      +eletero() int
      +energia() int
      +eletbenVan() boolean
      +kepessegLeirasa() String
      +harcstilusNeve() String
      +toString() String
    }
    class Lovag
    class Varazslo
    class Ijasz
    class Ellenfel
    class Harcstilus {
      <<interface>>
      +nev() String
      +tamadoSebzes(int) int
      +kapottSebzes(int) int
    }
    class Kiegyensulyozott
    class Agressziv
    class Vedekezo
    class HarcMuveletKivetel {
      <<exception>>
      +HarcMuveletKivetel(String)
    }
    class HarcKezelo {
      -Random veletlen
      +ujEllenfel(int) Ellenfel
      +ellenfelKore(Ellenfel, Harcos) String
      +hullamPontja(int, Harcos) int
    }
    class PontTar {
      -String FEJLEC
      -Path fajlUt
      +PontTar()
      +PontTar(Path)
      +betolt() List~Pontszam~
      +ment(List~Pontszam~) void
    }
    class Pontszam {
      <<record>>
      -String jatekosNev
      -String harcosTipus
      -int pont
      +jatekosNev() String
      +harcosTipus() String
      +pont() int
      +compareTo(Pontszam) int
      +toString() String
    }
    Harcos <|-- Lovag
    Harcos <|-- Varazslo
    Harcos <|-- Ijasz
    Harcos <|-- Ellenfel
    Harcstilus <|.. Kiegyensulyozott
    Harcstilus <|.. Agressziv
    Harcstilus <|.. Vedekezo
    Harcos "1" --> "1" Harcstilus : használja
    Futtato "1" --> "1" HarcKezelo : meghívja
    Futtato "1" --> "1" PontTar : mentést kér
    Futtato "1" --> "0..*" Pontszam : ranglistában tárolja
    Futtato ..> Harcos : játékost választ
    HarcKezelo ..> Ellenfel : létrehozza
    HarcKezelo ..> Harcos : harcoltat
    PontTar ..> Pontszam : beolvassa és menti
    Pontszam ..|> Comparable~Pontszam~
    Harcos ..> HarcMuveletKivetel : eldobhatja
```

Az osztályok négy csomagba és négy fájlba vannak rendezve. A lovag, varázsló, íjász, ellenfél, harcstílusok és harci kivétel a `Harcos.java` fájlban egymásba ágyazott típusok; a `Pontszam` rekord a `PontTar.java` fájlban található.

Szerkeszthető PlantUML-forrás: [`osztalydiagram.puml`](osztalydiagram.puml).
