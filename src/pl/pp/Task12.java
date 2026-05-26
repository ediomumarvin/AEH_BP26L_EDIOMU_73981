package pl.pp;
import java.io.*;
import java.util.*;

public class Task12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter input file path:");
        String inputPath = sc.nextLine();

        System.out.println("Enter output file path:");
        String outputPath = sc.nextLine();

        int lineCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(inputPath))) {

            while (br.readLine() != null) {
                lineCount++;
            }

            System.out.println("Number of lines: " + lineCount);

            FileWriter writer = new FileWriter(outputPath);

            writer.write("Input file: " + inputPath + "\n");
            writer.write("Number of lines: " + lineCount);

            writer.close();

        } catch (IOException e) {
            System.out.println("Error handling file");
        }
    }
}