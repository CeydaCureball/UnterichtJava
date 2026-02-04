package U007_Schleifen;

public class Schleifen {

    public static void main(String[] args) {
        numbersSchleifen();
    }

    public void hungryLoop() {
        boolean hungry = true; // C#: bool -> Java: boolean
        while (hungry) {
            //cook();
            //eat();
        }
    }

    public boolean loginLoopDoWhile() { // C#: bool -> Java: boolean
        int loginAttempt = 1;
        do {
            loginAttempt++;
        } while (loginAttempt <= 3);
        return false;
    }

    public boolean loginLoopFor() {
        int loginAttempts = 3;
        for (int i = 1; i <= loginAttempts; i++) {
            System.out.println("Login attempt #" + i);
        }
        return false;
    }
    public static void numbersSchleifen() {
        int a, c;
        int b, d;
        a = c = 10;
        b = d = 20;

        while (b > 5) {
            b -= 5;
            a += 2;
        }

        do {
            d -= 5;
            c += 2;
        } while (d > 5);

        System.out.println(a);
        System.out.println(c);
    }
}
