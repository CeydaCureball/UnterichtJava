# Übungsaufgabe: Kapselung bei einem Spielautomaten

## 🎮 Szenario

Ein **Spielautomat** speichert die aktuelle Punktzahl eines Spielers.\
Der Punktestand darf **nicht direkt verändert werden**, sondern nur über
**gültige Spielaktionen**.

------------------------------------------------------------------------

## 📘 Gegebener (schlechter) Code

``` java
public class GameMachine {

    public int score;

}
```

------------------------------------------------------------------------

## ❗ Problem

Von außen wäre möglich:

``` java
machine.score = -9999;
```

➡️ **Ungültiger Zustand**\
➡️ **Keine Kontrolle**\
➡️ **Keine Kapselung**

------------------------------------------------------------------------

# 🛠️ Arbeitsauftrag

### 1️⃣ Kapselung herstellen

-   Sorge dafür, dass die Punktzahl **nicht mehr direkt veränderbar**
    ist.
-   Verhindere, dass ein **negativer Punktestand** entstehen kann.

------------------------------------------------------------------------

### 2️⃣ Sinnvolle öffentliche Aktionen überlegen

Der Automat soll nur erlauben:

-   **Punkte sammeln** → nur **positive Werte**
-   **Spiel zurücksetzen**

Überlege:

-   Welche **Methoden** braucht der Automat?
-   Welche Daten müssen **private** sein?

------------------------------------------------------------------------

### 3️⃣ Interne Logik verstecken

-   Prüflogik soll **nicht von außen sichtbar** sein.
-   Nutze bei Bedarf **private Hilfsmethoden**.

------------------------------------------------------------------------

# 🧠 Reflexionsfrage

> Warum ist eine Methode wie `setScore(int)` **keine gute Lösung**,
> obwohl sie kapselt?
