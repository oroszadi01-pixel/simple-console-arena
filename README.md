# Konzol Aréna

Egyszerű, magyar nyelvű Java konzoljáték. Válassz harcost, küzdj meg három ellenféllel, és próbálj minél több pontot szerezni.

## Indítás

Szükséges: JDK 17 vagy újabb és Maven 3.8 vagy újabb.

```text
mvn clean compile
mvn exec:java
```

IntelliJ IDEA-ban ezt a mappát vagy a `pom.xml` fájlt nyisd meg. A program belépési pontja a `felulet.Futtato` osztály.

Példa a kezdőképernyőre:

```text
=== KONZOL ARÉNA ===
1. Új bajnokság
2. Ranglista
3. Kilépés
Választás:
```

## A kód felépítése

A program négy Java-fájlra és négy szerepkörre van bontva:

- `src/main/java/felulet/Futtato.java`: konzolmenü és felhasználói bemenet.
- `src/main/java/modell/Harcos.java`: absztrakt harcos, a lovag, varázsló, íjász és ellenfél, a harcstílusok, valamint a saját harci kivétel.
- `src/main/java/szolgaltatas/HarcKezelo.java`: hullámok, pontszámítás és az ellenfél véletlenszerű köre.
- `src/main/java/tarolas/PontTar.java`: ranglista-CSV beolvasása és mentése, valamint a `Pontszam` rekord.

## Tervezési minta

A **Strategy (stratégia)** mintát a `Harcos.Harcstilus` interfész és a `Harcos.Kiegyensulyozott`, `Harcos.Agressziv`, `Harcos.Vedekezo` megvalósítások mutatják be. A harcos futás közben kiválasztott stratégiát használja, így ugyanaz a támadás más sebzést és védelmet adhat.

## A feladatkiírás követelményei

A kód bemutatja a privát mezőket, konstruktoros ellenőrzést, absztrakciót, öröklést, felüldefiniálást, futásidejű polimorfizmust, generikus `List` kollekciót, rendezést, bemenetellenőrzést, saját kivételt, CSV-fájlkezelést try-with-resources használatával és a Strategy mintát. A felület, modell, szolgáltatás és tárolás külön csomagban található. A részletesebb ábra és a felhasználói történetek a `docs` mappában vannak.

## Játékszabályok röviden

- Három hullám, hullámonként egy véletlenszerű akciókat választó ellenfél.
- Az alaptámadás 10 energiát ad vissza; a különleges képesség 45 energiába kerül.
- A lovag és az íjász két saját kört vár a képesség újrahasználata előtt, a varázsló egyet.
- A pihenés 25 energiát és 10 ÉP-t ad vissza, közben az ellenfél lép.
- A győztes hullám után 35 ÉP és 30 energia jár.
- Az eredmények a `data/pontok.csv` UTF-8-as, pontosvesszővel tagolt fájlba kerülnek.

## Felhasználói történetek

- Játékosként lovagot, varázslót vagy íjászt akarok választani.
- Harcosként támadni, különleges képességet használni vagy pihenni akarok.
- Szeretném megtekinteni az elmentett eredményeket.

## Készítő

Orosz Ádám
