package pl.pp;
import java.util.Scanner;
public class Temperature {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double celcius;
        while(true) {
            System.out.println("Enter your temperature:");
            celcius = scanner.nextDouble();
            if(celcius==-1){
                System.out.println("Program stopped");
                break;
            }
            double Fahrenheit = (1.8*celcius)+32.0;
            double Kelvin = celcius+273.16;
            System.out.printf("Temperature in Celsius: %.2f%n", celcius);
            System.out.printf("Temperature in Fahrenheit: %.2f%n", Fahrenheit);
            System.out.printf("Temperature in Kelvin: %.2f%n", Kelvin);

            }scanner.close();
        }
    }
