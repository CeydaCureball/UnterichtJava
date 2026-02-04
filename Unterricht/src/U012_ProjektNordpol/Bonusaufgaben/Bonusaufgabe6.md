# 🚀 Bonus-Projekt 6: Produktionsaufträge & Auftragslogik

## 📖 Story
Der Weihnachtsmann produziert nicht mehr einfach irgendetwas.  
Stattdessen gibt es jetzt **konkrete Produktionsaufträge**:

> „100 Spielzeugautos für Berlin, 50 Puppen für Paris!“

Deine Aufgabe ist es, ein System zu bauen, das solche Aufträge verwalten und abarbeiten kann.

---

## 🆕 Neues Konzept (Einführung)
### Eigene einfache Klasse
Bisher habt ihr nur mit der Klasse `Elf` gearbeitet.  
Jetzt kommt eine **neue, einfache Datenklasse** hinzu:

- Eine Klasse kann auch **nur Daten speichern**
- Objekte können als **Parameter** an Methoden übergeben werden

---

## 🔨 Aufgabenstellung

### Teil 1: Produktionsauftrag erstellen
Erstelle eine neue Klasse:

```
Produktionsauftrag
```

Mit folgenden Variablen:
- `typ` (String) – z. B. „Autos“, „Puppen“, „Bücher“
- `menge` (int) – wie viele Geschenke produziert werden sollen

Erstelle einen passenden Konstruktor.

---

### Teil 2: Auftrag bearbeiten
Erweitere die Klasse `Elf` um eine Methode:

```
public void bearbeiteAuftrag(Produktionsauftrag auftrag)
```

Regeln:
- Der Elf produziert Geschenke für diesen Auftrag
- Die produzierte Menge wird von `auftrag.menge` abgezogen
- Wenn die Menge 0 erreicht, ist der Auftrag abgeschlossen

Ausgabe:
```
Flöckchen bearbeitet Auftrag: 100 Autos
```

---

### Teil 3: Auftrag abschließen
Wenn ein Auftrag erledigt ist (`menge == 0`):
```
✅ Auftrag abgeschlossen!
```

---
