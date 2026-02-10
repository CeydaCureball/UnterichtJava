package U019_Vererbung;

class Hund extends Tier {
    @Override
    void machLaut() {
        System.out.println("Der Hund bellt: Wuff Wuff!");
    }
    void tuwasHund(){
        System.out.println("Hund tut was!");
    }
}
