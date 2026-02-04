package U000_PruefungsVorbereitung.Konstruktor;

public class Student {
    int id = 0;
    String name = "unknown";

    Student (int id){
        this.id = id;
    }

    Student (String name){
        this.name = name;
    }

    public Student(int id, String name) {
        this(id);
        this.name = name;

    }


    public static void main(String[] args) {
      Student s = new Student(123, "Peter");
      System.out.println(s.id + ":"+ s.name);
    }
}
