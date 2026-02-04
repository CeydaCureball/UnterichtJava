# 🧝 Tag 2: Elfen als Produktionseinheiten

## 📖 Story: Die Elfen organisieren sich

Der Weihnachtsmann ruft euch zu sich:  
"Das System funktioniert für die Gesamtproduktion, aber jeder Elf arbeitet unterschiedlich! Manche sind schnell, manche langsam. Manche spezialisieren sich auf Autos, andere auf Puppen. Wir brauchen ein System, das jeden Elfen einzeln verwaltet!"

Ein Elf namens Flöckchen meldet sich:  
"Ich habe heute 12 Spielzeugautos gebaut!"

Ein anderer Elf namens Zipfel ruft:  
"Und ich habe 8 Puppen fertiggestellt!"

Eure neue Herausforderung:  
Erstellt eine Klasse `Elf`, die jeden Elfen mit seinen individuellen Produktionsdaten repräsentiert!

---

## 🔨 Aufgabe 4: Die Elf-Klasse erstellen (Objektvariablen & Objektmethoden)

### Aufgabenstellung

Erstellt eine neue Klasse `Elf` mit folgenden Objektvariablen (Instanzvariablen):

- name (String) – Name des Elfen
- produktivitaet (double) – Geschenke pro Stunde
- produzierteGeschenke (int) – Anzahl bisher produzierter Geschenke

Erstellt folgende Objektmethoden:

- **Konstruktor**
    - Parameter: name, produktivitaet
    - Initialisiert die Variablen
    - produzierteGeschenke startet bei 0

- **Methode produzieren**
    - Parameter: int stunden
    - Berechnet neue Geschenke: produktivitaet * stunden
    - Addiert sie zu produzierteGeschenke
    - Gibt aus:  
      "[Name] hat [X] Geschenke in [stunden] Stunden produziert!"

- **Methode gibStatus**
    - Gibt den aktuellen Produktionsstatus des Elfen aus
    - Format:  
      "Elf [Name]: [produzierteGeschenke] Geschenke (Produktivität: [produktivitaet]/h)"

---

## 🔨 Aufgabe 5: Teamstatistiken (Klassenvariablen & Klassenmethoden)

### Aufgabenstellung

Der Weihnachtsmann fragt:  
"Wie viele Elfen arbeiten insgesamt? Und wie viele Geschenke haben ALLE zusammen produziert?"

Erweitert die Klasse `Elf`:

- **Klassenvariablen (static):**
    - gesamtElfen (int) – Zählt alle erstellten Elfen
    - gesamtGeschenkeAllerElfen (int) – Summe aller produzierten Geschenke

- **Anpassungen:**
    - Im Konstruktor:
        - Erhöht gesamtElfen um 1
    - In der Methode produzieren:
        - Addiert neue Geschenke zu gesamtGeschenkeAllerElfen

- **Klassenmethode gibTeamstatistik:**
    - static Methode (kann ohne Objekt aufgerufen werden)
    - Gibt aus:  
      "🎄 Teamstatistik: [X] Elfen haben insgesamt [Y] Geschenke produziert!"
