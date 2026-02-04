# 🐶 Übungsaufgabe – Haustiere mit private und static

Diese Aufgabe vertieft den Einsatz von **Zugriffmodifikatoren** (`private`, `public`) sowie **statischen** und **nicht-statischen** Konzepten in der Objektorientierung. Du erstellst eine Klasse `Pet`, modellierst einfache Verhaltensweisen und zählst, wie viele Haustiere insgesamt erzeugt wurden.

---

## Teil A – Klasse `Pet` mit privaten Attributen

Erstelle die Klasse `Pet` mit folgenden **privaten Objektvariablen**:

- private String name
- private int age
- private String sound

Zusätzlich gibt es eine **statische, private Variable**:

- private static int petCounter

Diese Variable zählt, wie viele Haustiere erzeugt wurden.

---

## Teil B – Konstruktor

Erstelle einen Konstruktor:

`public Pet(String name, int age, String sound)`

Der Konstruktor soll:

- die Attribute name, age und sound setzen
- den statischen Zähler petCounter um **1 erhöhen**

---

## Teil C – Nicht-statische Methode `haveBirthday()`

Implementiere eine Methode:

`public void haveBirthday()`

Diese Methode soll:

- age um 1 erhöhen
- eine passende Ausgabe erzeugen, z. B.:  
  `"Bella hat Geburtstag und ist jetzt 5 Jahre alt!"`

---

## Teil D – Nicht-statische Methode `makeSound()`

Implementiere eine Methode:

`public void makeSound()`

Diese Methode gibt den Laut des Haustiers aus, z. B.:

`"Bella macht: Wuff!"`

---

## Teil E – Eigene zusätzliche Methode

Füge der Klasse eine weitere sinnvolle **nicht-statische** Methode hinzu.  
Beispiele:

- feed()
- rename(String newName)
- describe()

Oder ergänze neue private Variablen und verwalte sie über Methoden.

---

## Teil F – Statische Methode `printTotalPets()`

Erstelle eine Methode:

`public static void printTotalPets()`

Sie soll die Anzahl aller erstellten Haustiere ausgeben:

`"Es wurden bisher X Haustiere erstellt."`

Die Methode darf nur auf die statische Variable petCounter zugreifen.

---

## Teil G – Testklasse `PetDemo` mit main()

Erstelle die Klasse `PetDemo` mit einer main-Methode. Das Programm soll:

1. Drei Pet-Objekte erzeugen
2. Bei zwei Haustieren haveBirthday() aufrufen
3. Alle Haustiere ausgeben (Name, Alter, Sound)
4. Bei jedem Haustier makeSound() aufrufen
5. Am Ende printTotalPets() aufrufen

**Beispielausgabe:**

- Bella hat Geburtstag und ist jetzt 4 Jahre alt!
- Max hat Geburtstag und ist jetzt 2 Jahre alt!

- Bella, 4 Jahre, macht: Wuff!
- Max, 2 Jahre, macht: Miau!
- Luna, 1 Jahr, macht: Quiek!
- Es wurden bisher 3 Haustiere erstellt.
