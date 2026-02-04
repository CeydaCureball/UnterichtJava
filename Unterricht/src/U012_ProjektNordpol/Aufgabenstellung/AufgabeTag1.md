# 🎄 Die Weihnachtsgeschenke-Produktion retten! 🎁

## 📋 Projektübersicht

**Szenario:**  
Am Nordpol herrscht Chaos! Die Geschenkeproduktion läuft völlig unorganisiert ab, und der Weihnachtsmann ist verzweifelt. Die Elfen arbeiten durcheinander, niemand weiß genau, wie viele Geschenke noch produziert werden müssen, und die Qualitätskontrolle ist ein Desaster.

Ihr wurdet als IT-Spezialisten engagiert, um ein Produktionsverwaltungssystem zu entwickeln, das die Weihnachtsgeschenke-Produktion rettet!

⚠️ **WARNUNG:**  
Der Grinch hat versucht, das alte System zu sabotieren, indem er alle Daten öffentlich zugänglich gemacht hat (`public` überall!). Dadurch konnte er heimlich Geschenkzahlen manipulieren und Chaos verursachen.

Eure Aufgabe ist es, ein **sicheres System** zu bauen, das der Grinch nicht sabotieren kann!

---

## 🎯 Lernziele

In diesem Projekt werdet ihr folgende Konzepte anwenden:

- ✅ Primitive Datentypen
- ✅ Operatoren (arithmetisch, Vergleich, logisch)
- ✅ Ablaufsteuerung (`if-else`, `switch-case`)
- ✅ Methoden definieren und aufrufen
- ✅ Objektmethoden und Objektvariablen (Instanzvariablen)
- ✅ Klassenvariablen und Klassenmethoden (`static`)
- ✅ Zugriffsmodifikatoren (`private`, `public`) – der Schutz gegen den Grinch!

---

## 🎅 Tag 1: Die chaotische Werkstatt

### 📖 Story: Der erste Tag am Nordpol

Ihr kommt am Nordpol an und betretet die Werkstatt. Überall liegen halbfertige Geschenke herum.  
Ein Elf rennt vorbei und schreit:

> „Wie viele Spielzeugautos haben wir produziert? Ich weiß es nicht mehr!“

Ein anderer Elf antwortet:

> „Ich glaube 42 … oder waren es 24?“

Der Weihnachtsmann seufzt:

> „Wir brauchen dringend ein System, das uns hilft zu zählen, zu berechnen und Entscheidungen zu treffen!“

---

## 🔨 Aufgabe 1: Geschenke zählen (Datentypen & Operatoren)

### Aufgabenstellung

Erstellt eine Klasse **`Produktionsverwaltung`** mit einer `main`-Methode.  
In dieser Methode sollt ihr:

- Variablen für verschiedene Geschenktypen anlegen:
    - `spielzeugautos` (ganze Zahl)
    - `puppen` (ganze Zahl)
    - `buecher` (ganze Zahl)
    - `geschenkeProduziert` (ganze Zahl) – Gesamtsumme aller produzierten Geschenke
- Berechnet die **Gesamtzahl** der produzierten Geschenke.
- Berechnet den **Durchschnitt** der produzierten Geschenke pro Kategorie (als Kommazahl).
- Gebt **alle Ergebnisse in der Konsole** aus.

---

## 🔨 Aufgabe 2: Produktionsentscheidungen treffen (`if-else` & `switch-case`)

### Aufgabenstellung

Erweitert eure `main`-Methode:

### 1. Produktionsziel prüfen (`if-else`)

- Das Produktionsziel beträgt **500 Geschenke**
- Prüft, ob das Ziel erreicht wurde:
    - Wenn erreicht:  
      `🎉 Ziel erreicht! Die Weihnachtsproduktion läuft!`
    - Wenn nicht erreicht:  
      `⚠️ Noch X Geschenke fehlen bis zum Ziel!`
    - Wenn überschritten:  
      `🌟 Ziel übertroffen! X Geschenke mehr produziert!`

### 2. Produktionsstatus ermitteln (`switch-case`)

- Erstellt eine Variable `produktionsphase` (`int`): `1`, `2`, `3` oder `4`
- Verwendet `switch-case`, um die Phase auszugeben:
    - `1`: Phase 1: Planung
    - `2`: Phase 2: Produktion läuft
    - `3`: Phase 3: Qualitätskontrolle
    - `4`: Phase 4: Verpackung & Versand
    - `default`: Unbekannte Phase

---

## 🔨 Aufgabe 3: Hilfsmethoden erstellen (Methoden)

### Aufgabenstellung

Die `main`-Methode wird unübersichtlich.  
Lagert Funktionalität in **Methoden** aus:

### Methode `berechneGesamt`

- **Parameter:** `int autos`, `int puppen`, `int buecher`
- **Rückgabewert:** `int`
- Berechnet und gibt die Gesamtsumme zurück

### Methode `berechneDurchschnitt`

- **Parameter:** `int gesamt`, `int anzahlKategorien`
- **Rückgabewert:** `double`
- Berechnet und gibt den Durchschnitt zurück

### Methode `pruefeProduktionsziel`

- **Parameter:** `int aktuelleProduktion`, `int ziel`
- **Rückgabewert:** `void`
- Prüft das Ziel und gibt die passende Nachricht aus

### 🔁 Refactoring

- Ruft **alle Methoden** in der `main`-Methode auf
- Vermeidet doppelte Logik
- Sorgt für sauberen, gut lesbaren Code
