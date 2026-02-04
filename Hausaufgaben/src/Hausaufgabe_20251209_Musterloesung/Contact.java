package Hausaufgabe_20251209_Musterloesung;

/**
 * Die Contact-Klasse repräsentiert EINEN einzelnen Kontakt.
 * Sie speichert Name, Telefonnummer, E-Mail und Wohnort.
 * Sie hat KEIN Wissen über andere Kontakte.
 */
public class Contact {

    // Attribute eines Kontakts
    private String name;
    private String phoneNumber;
    private String email;
    private String city;

    /**
     * Konstruktor zum Erstellen eines neuen Kontakts.
     * @param name Name des Kontakts
     * @param phoneNumber Telefonnummer
     * @param email E-Mail-Adresse
     * @param city Wohnort
     */
    public Contact(String name, String phoneNumber, String email, String city) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.city = city;
    }

    // Getter – werden vom ContactManager benötigt, z.B. für Suche
    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    /**
     * toString() dient zur Darstellung eines Kontakts als lesbarer Text.
     * Wird automatisch aufgerufen, wenn man den Kontakt ausgibt.
     */
    @Override
    public String toString() {
        return "Name: " + name + System.lineSeparator() +
                "Telefon: " + phoneNumber + System.lineSeparator() +
                "E-Mail: " + email + System.lineSeparator() +
                "Wohnort: " + city;
    }
}
