package day8_practice;
import java.io.*;
public class FileDemo {
    public static void main(String[] args) {
        String filename = "example.txt";

        // 🔹 Create and write to the file
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello Sachin!\nWelcome to Java file handling.");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // 🔹 Read from the file
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Reading file content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}