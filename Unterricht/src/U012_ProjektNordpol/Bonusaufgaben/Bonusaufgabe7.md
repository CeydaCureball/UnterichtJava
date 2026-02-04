# 🚀 Bonus-Projekt 7: Produktionshistorie

## 📖 Story
Der Weihnachtsmann fragt:
> „Was genau hat ein Elf heute eigentlich gemacht?“

Dafür soll jeder Elf seine **Produktionshistorie** speichern.

---

## 🆕 Neues Konzept (Einführung)
### ArrayList als Verlauf (Logbuch)
- Eine Liste kann auch genutzt werden, um **Abläufe zu speichern**
- Jeder Eintrag beschreibt eine Aktion

---

## 🔨 Aufgabenstellung

### Teil 1: Historie anlegen
Erweitere die Klasse `Elf` um:
- eine `ArrayList<String> produktionsHistorie`

Bei jedem Produktionsaufruf soll ein Text gespeichert werden, z. B.:
```
4 Stunden gearbeitet – 20 Geschenke produziert
```

---

### Teil 2: Historie anzeigen
Erstelle eine Methode:

```
public void zeigeProduktionsHistorie()
```

Diese Methode:
- gibt alle Einträge nummeriert aus
- verwendet eine Schleife

---

### Teil 3: Zusammenfassung
Am Ende der Ausgabe:
- Anzahl der Einträge
- Letzte Produktionsaktion

---

## 🎯 Lernziele
- Arbeiten mit Listen
- Schleifen mit Index
- Nachvollziehbarkeit von Programmläufen