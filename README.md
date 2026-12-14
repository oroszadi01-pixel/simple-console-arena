# Konzol Aréna

Egyszerű, magyar nyelvű Java konzoljáték. Válassz harcost, küzdj meg három ellenféllel, és próbálj minél több pontot szerezni.

## Indítás

Szükséges: JDK 17 vagy újabb és Maven 3.8 vagy újabb.

```text
mvn clean compile exec:java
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

A `felulet.Futtato` állítja össze az objektumokat. A `KonzolMenu` a főmenüben választott képernyőt nyitja meg. A `HarciKepernyo` vezeti a párbeszédet harc közben, a `RanglistaKepernyo` megjeleníti az eredményeket és visszajelzést ad a mentésről. A `KarakterValaszto` kínálja fel a karaktereket és stílusokat, a `KonzolBemenet` kezeli a billentyűzetről érkező választ. A `Bajnoksag` vezeti a hullámokat, a köröket, a pontokat és a jutalmakat. A `HarcKezelo` választja ki és hajtja végre a gépi ellenfél válaszát.

A `modell` csomagban vannak a harcosok és a `Pontszam` rekord. A `modell.stilus` tartalmazza a cserélhető sebzési szabályokat. A `Ranglista` rendezi az eredményeket, a `PontTar` kezeli a CSV-fájlt. A ranglista megnyitáskor olvas, a mentés pedig az aktuális fájl sikeres beolvasása után rögzíti az új eredményt.

```text
mvn clean test
```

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
