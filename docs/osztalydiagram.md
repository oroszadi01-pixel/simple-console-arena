# Osztálydiagram

## A harcos és a cserélhető stílus

```mermaid
classDiagram
    Harcos <|-- Lovag
    Harcos <|-- Varazslo
    Harcos <|-- Ijasz
    Harcos <|-- Ellenfel
    Harcos --> Harcstilus
    Harcstilus <|.. Agressziv
    Harcstilus <|.. Vedekezo
    Harcstilus <|.. Kiegyensulyozott
```

## Játékvezérlés és eredménytárolás

```mermaid
classDiagram
    Futtato ..> KonzolMenu
    Futtato ..> PontTar
    KonzolMenu --> HarciKepernyo
    KonzolMenu --> RanglistaKepernyo
    HarciKepernyo --> KarakterValaszto
    HarciKepernyo --> Bajnoksag
    Bajnoksag --> HarcKezelo
    Bajnoksag --> Harcos
    RanglistaKepernyo --> Ranglista
    RanglistaKepernyo --> PontRogzito
    Ranglista --> PontOlvaso
    PontOlvaso <|.. PontTar
    PontRogzito <|.. PontTar
```

Az objektumokat a `Futtato.main()` köti össze. A `PontTar` ugyanazt a CSV-fájlt használja a két külön feladathoz. [PlantUML-forrás](osztalydiagram.puml).
