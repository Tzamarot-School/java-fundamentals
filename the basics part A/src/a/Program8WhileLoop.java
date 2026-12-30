package a;

import java.util.Scanner;

public class Program8WhileLoop {

    public static void main(String[] args) {
        String password = "123";
        Scanner sc = new Scanner(System.in);
        String input = "";
        while (!input.equals(password)) {
            System.out.print("Enter password: ");
            input = sc.nextLine();
        }
        System.out.println("You are logged in");
    }
}
