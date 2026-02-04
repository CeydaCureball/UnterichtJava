package U000_PruefungsVorbereitung.AdvancedForLoop;

public class Test {

    public static void main(String[] args) {

        String[] flowers = {"lotus", "lily", "rose", "jasmin"};

        for (String c : flowers) {

            if(c.length() < 4){
                continue;
            }
            System.out.println(c + " ");
            if(c.length()== 4) break;

        }
    }
}
