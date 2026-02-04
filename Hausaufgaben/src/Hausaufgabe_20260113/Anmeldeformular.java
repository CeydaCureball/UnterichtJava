package Hausaufgabe_20260113;
import java.util.Scanner;

public class Anmeldeformular {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Anmeldeformular ===");

        while (true) {
            try {
                System.out.print("Name eingeben: ");
                String name = sc.nextLine();


                if (name.equalsIgnoreCase("exit")) {
                    System.out.println("Programm beendet.");
                    break;
                }

                validateName(name);

                System.out.print("Alter eingeben: ");
                int alter = Integer.parseInt(sc.nextLine());

                if (alter < 0 || alter > 120) {
                    throw new IllegalArgumentException("Alter unrealistisch.");
                }
                String[] hobbys = {"Lesen", "Sport"};

                Person person = new Person(name, alter, hobbys);
                System.out.println("Person added!:");
                System.out.println(person);

                System.out.print("Welches Hobby anzeigen? (Index): ");
                int index = Integer.parseInt(sc.nextLine());
                person.printHobby(index);

                /*Dieser Code block habe ich nur beim Testen "Exception Handling" geschrieben*/


            } catch (NumberFormatException e) {
                System.out.println("Fehler: Bitte eine Zahl eingeben.");

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Fehler: Hobby-Index existiert nicht.");

            } catch (NullPointerException e) {
                System.out.println("Fehler: Null-Wert entdeckt.");

            } catch (IllegalArgumentException e) {
                System.out.println("Fehler: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Unbekannter Fehler aufgetreten.");
            }
        }
        sc.close();

    }
    public static void validateName(String name) {
        if (name == null) {
            throw new NullPointerException("Name ist null.");
        }

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name darf nicht leer sein.");
        }

        if (!name.matches("[a-zA-ZäöüÄÖÜß]+")) {
            throw new IllegalArgumentException("Name darf nur Buchstaben enthalten.");
        }
    }
}
