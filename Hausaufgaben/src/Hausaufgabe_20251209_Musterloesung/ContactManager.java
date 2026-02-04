package Hausaufgabe_20251209_Musterloesung;

import java.util.ArrayList;
import java.util.List;

/**
 * Der ContactManager verwaltet ALLE Kontakte.
 * Er führt die Geschäftslogik aus: hinzufügen, anzeigen, suchen, löschen.
 * Er selbst hat KEINE Benutzerinteraktion – das passiert in ContactApp.
 */
public class ContactManager {

    // Liste aller gespeicherten Kontakte
    private List<Contact> contacts;

    /**
     * Konstruktor erstellt eine leere Kontaktliste.
     */
    public ContactManager() {
        contacts = new ArrayList<>();
    }

    /**
     * Fügt einen neuen Kontakt zur Liste hinzu.
     */
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    /**
     * Gibt alle gespeicherten Kontakte formatiert aus.
     */
    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Es sind noch keine Kontakte gespeichert.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("[" + (i + 1) + "]"); // Anzeige beginnt bei 1
            System.out.println(contacts.get(i));
            System.out.println("--------------------");
        }
    }

    /**
     * Sucht Kontakte anhand eines Namens oder Teilstrings.
     */
    public List<Contact> searchContactsByName(String namePart) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().contains(namePart)) {
                result.add(c);
            }
        }

        return result;
    }

    /**
     * Löscht einen Kontakt anhand des Index.
     */
    public boolean deleteContactByIndex(int index) {
        if (index < 0 || index >= contacts.size()) {
            return false;
        }
        contacts.remove(index);
        return true;
    }

    /**
     * Wird benötigt, um festzustellen, ob überhaupt Kontakte existieren.
     */
    public int getContactCount() {
        return contacts.size();
    }
}
