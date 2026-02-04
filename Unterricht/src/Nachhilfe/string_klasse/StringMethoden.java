package Nachhilfe.string_klasse;

public class StringMethoden {

    /**
     * Relevante Methoden der String-Klasse:
     * toUpperCase()
     * toLowerCase()
     * trim()
     * length()
     * substring()
     * indexOf()
     * concat()
     * contains()
     * equals()
     * equalsIgnoreCase()
     * compareTo()
     * compareToIgnoreCase()
     */

    static void trim() {
        /**
         * trim() entfernt alle Leerzeichen am Anfang oder Ende eines Strings.
         * Leerzeichen, die nicht am Anfang oder Ende sind, werden nicht entfernt!!
         */
        String s1 = "  timo ";
        s1 = s1.trim(); //Ausgabe: "timo"

        String s2 = "tim  o ";
        s2 = s2.trim(); //Ausgabe: "tim  o"
    }

    static void substring() {
        /**
         * substring() kann als Parameter entweder nur einen beginIndex, oder auch zusätzlich
         * einen endIndex entgegennehmen:
         * substring(int beginIndex)
         * ODER
         * substring(int beginIndex, int endIndex)
         *
         * (es gibt noch mehr Überladungen, aber die beiden sind die für uns relevanten)
         */

        String s1 = "timo";
        /**
         * Java schaut sich den String als char-Array an: [t], [i], [m], [o]
         * Arrays sind ja bekanntlich 0-basiert, d.h. [t] ist an Stelle 0, [i] an Stelle 1 usw.
         * Dadurch, dass wir den beginIndex 1 übergeben haben,
         * wird jetzt ein Teilstring ab Stelle 1 [i] bis zum Ende des Strings erzeugt: "imo"
         */
        s1 = s1.substring(1); //Ausgabe: "imo"


        String s2 = "timo";
        /**
         * [t], [i], [m], [o]
         *  0,   1,   2,   3
         *
         *  Es passiert zunächst das gleiche, wie mit nur einem Parameter:
         *  Es wird ein Teilstring ab dem beginIndex 1 erzeugt.
         *  Dieser Teilstring geht jetzt aber nicht bis zum letzten Zeichen [o],
         *  sondern nur bis zum endIndex - 1, da der endIndex exclusive ist
         *  endIndex ist 3 | 3-1=2, also bis [m]
         */
        s2 = s2.substring(1, 3); //Ausgabe: "im"

        /**
         * Wichtig: beginIndex und endIndex dürfen natürlich nicht größer als die Länge des Strings sein,
         * außerdem darf der beginIndex nicht größer als der endIndex sein und
         * die Indizes dürfen nicht negativ sein!!
         */
    }


    static void indexOf() {
        String s1 = "timo";

        /**
         * [t], [i], [m], [o]
         *  0,   1,   2,   3
         *
         *  Java schaut sich den String wieder als Array an und durchsucht das Array
         *  von links nach rechts nach dem übergebenen String "i".
         *
         *  Sobald Java ein "i" findet, gibt es den Index des "i" aus, also 1
         *  Wenn es mehrere "i" gibt, wird der Index des ERSTEN "i" von links ausgegeben!
         */
        int index1 = s1.indexOf("i"); //Ausgabe: 1

        /**
         * Man kann auch Strings mit mehreren Zeichen übergeben, wenn der String die Zeichen enthält,
         * wird der Index des 1. Zeichen ausgegeben, also "m" = Index 2
         */
        int index2 = s1.indexOf("mo"); //Ausgabe: 2

        /**
         * Wenn ein übergebener String nicht vorhanden ist, wird -1 ausgegeben
         */
        int index3 = s1.indexOf("a"); //Ausgabe: -1
    }


    static void compareTo() {

        /**
         * compareTo() vergleicht 2 Strings miteinander und schaut, welcher String "größer" ist.
         * "Größer" und "Kleiner" wird bei chars so definiert, dass ein char1 kleiner ist als char2,
         * wenn char1 VOR char2 in der Unicode-Tabelle auftaucht:
         * https://www.utf8-zeichentabelle.de/unicode-utf8-table.pl?names=-&utf8=dec&unicodeinhtml=hex
         *
         * Wichtig für uns: In der Unicode-Tabelle kommen zuerst alle Zahlen, dann alle Großbuchstaben
         * und dann alle Kleinbuchstaben alphabetisch sortiert
         * D.h.
         * 'a' ist kleiner als 'b', 'd' ist kleiner als 'x'
         * ABER
         * 'Z' ist kleiner als 'a', weil Großbuchstabe immer vor Kleinbuchstabe
         *
         *
         * Strings bestehen ja aus mehreren chars, daher wird hier Zeichen für Zeichen durchgegangen:
         * "aa" ist kleiner als "ab"
         *
         * Ausgabe:
         * Wenn s1 kleiner als s2 ist, kommt ein negativer Wert heraus
         * Wenn s1 gleich s2 ist, kommt 0 heraus
         * Wenn s1 größer als s2 ist, kommt ein positiver Wert heraus
         *
         * Die Höhe des Werts wird durch den Abstand der Zeichen in der Unicode-Tabelle bestimmt:
         * "a" ist 2 Stellen vor "c" in der Tabelle, daher kommt -2 heraus
         */
    }

    public static void main(String[] args) {
        compareTo();
    }

    static void hinweis() {
        /**
         * Merke: Die String-Klasse ist immutable!
         * Diese Methoden verändern nicht den String selbst, über den sie ausgeführt werden,
         * sondern geben ein neues String-Objekt zurück
         */

        String name = "TIMO";
        name.toLowerCase(); // kein Effekt, Rückgabewert der Methode wird nicht verwendet
        String nameKlein = name.toLowerCase(); // Rückgabewert wird in neuer Variable gespeichert

        //Wenn man eine Variable direkt bearbeiten will mit einer String-Methode, geht das so:
        name = name.toLowerCase();
    }


















}
