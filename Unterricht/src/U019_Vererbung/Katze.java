package U019_Vererbung;

// Unterklasse 2
class Katze extends Tier {
    @Override
    void machLaut() {
        System.out.println("Die Katze miaut: Miau!");
    }
    void tuwasKatze(){
        System.out.println("Katze tut was!");
    }
}
