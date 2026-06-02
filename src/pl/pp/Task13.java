package pl.pp;
import java.io.*;
import java.util.*;

import java.io.*;
import java.util.*;

public class Task13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String inputFile;

        while (true) {
            System.out.print("Enter input file path: ");
            inputFile = sc.nextLine();

            File file = new File(inputFile);

            if (file.exists()) {
                break;
            }

            System.out.println("File does not exist. Try again.");
        }

        System.out.print("Enter output file path: ");
        String outputFile = sc.nextLine();

        int wordCount = 0;
        Map<String, Integer> words = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\s+");

                for (String word : parts) {

                    word = word.toLowerCase().trim();

                    if (!word.isEmpty()) {

                        wordCount++;

                        if (words.containsKey(word)) {
                            words.put(word, words.get(word) + 1);
                        } else {
                            words.put(word, 1);
                        }
                    }
                }
            }

            System.out.println("Total words: " + wordCount);

            System.out.println("Word occurrences:");
            for (String word : words.keySet()) {
                System.out.println(word + " : " + words.get(word));
            }

            FileWriter writer = new FileWriter(outputFile);

            writer.write("Input file: " + inputFile + "\n");
            writer.write("Total words: " + wordCount + "\n\n");

            writer.write("Word occurrences:\n");

            for (String word : words.keySet()) {
                writer.write(word + " : " + words.get(word) + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error processing file.");
        }
    }
}