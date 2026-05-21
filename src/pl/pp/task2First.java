package pl.pp;
import java.util.Scanner;
public class task2First {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int days;
        while (true) {
            System.out.print("Enter the number of days:\n ");
            days = scanner.nextInt();
            if (days <= 0) {
                System.out.println("Program ended.");
                break;
            }
            int weeks = days / 7;
            int remainingDays = days % 7;

            System.out.println(days + " days is " + weeks + " weeks and " + remainingDays + " days.");
        }
        scanner.close();
    }
}
