Tag 3: Der Grinch-Angriff & Sicherheit

📖 Story: Der Sabotageversuch
Plötzlich stürmt der Weihnachtsmann in die Werkstatt, völlig außer Atem: "DER GRINCH WAR HIER! Er hat heimlich die Produktionszahlen manipuliert! Flöckchen hat angeblich -50 Geschenke produziert! Zipfels Produktivität wurde auf 999 gesetzt! DAS MUSS AUFHÖREN!"

Ihr untersucht den Code und findet das Problem: Alle Variablen sind public! Der Grinch konnte von außen direkt auf die Daten zugreifen und sie verändern:



Eure Mission: Macht das System Grinch-sicher durch richtige Zugriffsmodifikatoren!

🔨 Aufgabe 6: Kapselung einführen (private & public)

📚 Theorie-Einschub: Was sind Zugriffsmodifikatoren?
Zugriffsmodifikatoren kontrollieren, wer auf Variablen und Methoden zugreifen kann:
private: Nur innerhalb der eigenen Klasse zugänglich
🔒 Schützt Daten vor externem Zugriff
✅ Verwendung: Fast immer für Objektvariablen!
public: Von überall zugänglich
🔓 Öffentliche Schnittstelle
✅ Verwendung: Für Methoden, die von außen genutzt werden sollen
Die Regel: "Daten privat, Methoden öffentlich" (Geheimnisprinzip / Information Hiding)

Eure Mission: Macht das System Grinch-sicher durch richtige Zugriffsmodifikatoren!

Aufgabenstellung:
Schritt 1: Variablen schützen
Macht alle Objektvariablen in der Elf-Klasse private:

Schritt 2: Getter-Methoden erstellen
Erstellt öffentliche Methoden, um kontrolliert auf die Daten zuzugreifen:

Schritt 3: Setter-Methode mit Validierung
Erstellt eine Methode, um die Produktivität zu ändern – aber mit Sicherheitsprüfung: die Produktivität eines Elfen kann nur zwischen 0 und 10 liegen! Alles andere ist eine unerlaubte Manipulation des Systems!  Gebt eine Information über die aktualisierte Produktivität

🎯 Reflexionsfragen (Tag 3)
Beantwortet nach Abschluss des Projekts:
Warum sind private Variablen wichtig? Erklärt mit dem Grinch-Beispiel.
Was ist der Unterschied zwischen:Objektvariablen (Instanzvariablen) und Klassenvariablen (static)?
Objektmethoden und Klassenmethoden (static)?
Wann verwendet man Getter/Setter-Methoden? Wann reicht nur ein Getter?
Was passiert, wenn alle Variablen public wären? Nennt 3 konkrete Probleme.
✅ Abgabe-Checkliste
Euer Projekt ist vollständig, wenn:
Tag 1: Produktionsverwaltung mit Datentypen, Operatoren, if-else, switch-case, Methoden
Tag 2: Elf-Klasse mit Objektvariablen, Objektmethoden, Klassenvariablen, Klassenmethoden
Tag 3: Alle Variablen sind private, Getter/Setter mit Validierung implementiert
Code läuft ohne Fehler in Java UND C#
Reflexionsfragen beantwortet