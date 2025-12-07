package day8_practice;
import java.io.*;

public class FileHandling {
    public static void main(String[] args) {

        String filename = "example.txt";

        // 🔹 Write to the file
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write("Hello Sachin!\nWelcome to Java file handling.");
            writer.close();
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // 🔹 Read from the file using FileReader only
        try {
            FileReader reader = new FileReader(filename);
            int character;
            System.out.println("Reading file content:");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}