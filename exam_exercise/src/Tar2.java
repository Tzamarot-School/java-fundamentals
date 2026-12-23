import java.util.Scanner;

public class Tar2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start hour: ");
        int startHour = sc.nextInt();
        System.out.println("Enter start minute: ");
        int startMinute = sc.nextInt();
        System.out.println("Enter broadcast time in minutes: ");
        int broadcastMinutes = sc.nextInt();
        int endHour = startHour + broadcastMinutes / 60;
        int endMinute = startMinute + broadcastMinutes % 60;
        if (endMinute > 59) {
            startHour = startHour + 1;
            endMinute = endMinute % 60;
        }
        System.out.println(endHour);
        System.out.println(endMinute);


    }
}
