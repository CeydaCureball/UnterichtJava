package Hausaufgabe_20260113;

import java.util.Arrays;

public class Person {
    private String name;
    private int alter;
    private String[]  hobbys;

    public Person(String name, int alter, String[] hobbys) {
        this.name = name;
        this.alter = alter;
        this.hobbys = hobbys;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", alter=" + alter +
                ", hobbys=" + Arrays.toString(hobbys) +
                '}';
    }

    public void printHobby(int index) {
        System.out.println("Hobby: " + hobbys[index]);
    }
}
