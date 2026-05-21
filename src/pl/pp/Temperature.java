package pl.pp;
import java.util.Scanner;
public class Temperature {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;
        while (true){
            System.out.println("\n=== SIMPLE CALCULATOR ===");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            if (choice == 5) {
                System.out.println("Program ended.");
                break;
            }
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid option! Try again.");
                continue;
            }
            double num1, num2;
            System.out.print("Enter first number: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid number. Try again:");
                scanner.next();
            }
            num1 = scanner.nextDouble();
            System.out.print("Enter second number: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid number. Try again:");
                scanner.next();
            }
            num2 = scanner.nextDouble();
            double result;
            switch (choice) {
                case 1:
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Cannot divide by zero!");
                    } else {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    }
                    break;
            }
        }

            }
        }



