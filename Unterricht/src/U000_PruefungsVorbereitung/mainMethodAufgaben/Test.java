package U000_PruefungsVorbereitung.mainMethodAufgaben;

public class Test {
    public static void main(String[] args) {
        String[] placeholder = {"Test"};
        Test.main(placeholder);
    }
}

class nonPublicClass{
    public static void main(String[] args) {
        String[] placeholder = {"Test"};
        Test.main(placeholder);
    }

    private static void privateMethod(){
        String[] placeholder = {"Test"};
        Test.main(placeholder);
        nonPublicClass.main(placeholder);
    }
}
