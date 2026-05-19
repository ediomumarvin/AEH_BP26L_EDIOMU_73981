package pl.pp;
import java.util.Scanner;
public class AgeConverter {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("ENTER YOUR AGE IN YEARS: ");
        int age = scanner.nextInt();
        scanner.close();
        long seconds =(long)age*365*24*60*60;
        System.out.println("My age in seconds: "+seconds);

    }
}
