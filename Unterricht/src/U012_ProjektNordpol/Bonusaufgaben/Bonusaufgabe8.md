# 🚀 Bonus-Projekt 8: Produktionsregeln je Geschenktyp

## 📖 Story
Nicht jedes Geschenk ist gleich aufwendig.
Der Weihnachtsmann führt **Produktionsregeln je Geschenktyp** ein.

---

## 🆕 Neues Konzept (Einführung)
### switch-case mit fachlicher Bedeutung
- Unterschiedliches Verhalten je nach Eingabewert
- Klare, lesbare Regeln

---

## 🔨 Aufgabenstellung

### Teil 1: Produktion erweitern
Erweitere die Methode `produzieren`:

```
produzieren(int stunden, String geschenktyp)
```

---

### Teil 2: Produktionsregeln
Verwende `switch-case`:

- „Autos“ → normale Produktivität
- „Puppen“ → −20 % Produktivität
- „Bücher“ → +10 % Produktivität
- unbekannter Typ → keine Produktion + Warnung

Ausgabe bei Fehler:
```
⚠️ Unbekannter Geschenktyp!
```

---

## 🎯 Lernziele
- switch-case sicher anwenden
- Parameterabhängige Logik
- Reale Regeln modellieren