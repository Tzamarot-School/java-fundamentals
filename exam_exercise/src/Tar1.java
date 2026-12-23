import java.util.Scanner;

public class Tar1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int SEATS_IN_LINE = 12;
        System.out.print("Enter ticket number: ");
        int ticketNumber = sc.nextInt();
        int lineNumber = ticketNumber / SEATS_IN_LINE; // לחשב
        int seatNumber = ticketNumber % 12 + 1; // לחשב
        System.out.println("line: " + lineNumber);
        System.out.println("seat: " + seatNumber);
    }
}
