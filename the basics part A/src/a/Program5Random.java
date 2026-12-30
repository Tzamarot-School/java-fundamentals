package a;

import java.util.Random;

public class Program5Random {

    public static void main(String[] args) {
        // use Random object to generate random numbers
        Random rnd = new Random();

        int students = rnd.nextInt(10, 20);

        double distance = rnd.nextDouble(10, 20);

        System.out.println(students);
        System.out.println(distance);
    }
}
