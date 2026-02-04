package U016_ExceptionHandling;


public class Kontakt {
    private String name;
    private int telefonnumer;
    private String email;
    private String wohnort;

    public Kontakt() { }


    public Kontakt(String name, int telefonnumer, String email, String wohnort) {
        this.name = name;
        this.telefonnumer = telefonnumer;
        this.email = email;
        this.wohnort = wohnort;
    }

    @Override
    public String toString() {
        return "Kontakt : " +
                " Name: " + name +
                " Telefonnumer: " + telefonnumer +
                " Email: " + email +
                " Wohnort: " + wohnort;
    }

    public String getName() {
        return name;
    }

    public int getTelefonnumer() {
        return telefonnumer;
    }

    public String getEmail() {
        return email;
    }

    public String getWohnort() {
        return wohnort;
    }
}
