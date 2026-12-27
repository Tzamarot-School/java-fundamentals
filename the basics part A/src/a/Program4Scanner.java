package a;

import java.util.Scanner;

public class Program4Scanner {
    public static void main(String[] args) {

        // Use Scanner for input when you need to get data from user
        Scanner sc = new Scanner((System.in));

        System.out.print("Enter your name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter number of students in class: ");
        int students = sc.nextInt();

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        System.out.println(fullName);
        System.out.println(students);
        System.out.println(distance);

        sc.close();
    }
}
