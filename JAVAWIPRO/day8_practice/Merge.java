package day8_practice;

import java.io.*;

public class Merge {
    public static void main(String[] args) throws IOException {
        // Step 1: Create file1.txt
        FileWriter file1 = new FileWriter("file1.txt");
        file1.write("This is file one\n");
        file1.write("This file contains some data.\n");
        file1.write("JAVA is a programming language.\n");
        file1.close();

        // Step 2: Create file2.txt
        FileWriter file2 = new FileWriter("file2.txt");
        file2.write("This is file two\n");
        file2.write("This file also contains some data.\n");
        file2.write("File handling is important in JAVA.\n");
        file2.write("JAVA is used in many applications.\n");
        file2.close();

        // Step 3: Read both files
        BufferedReader reader1 = new BufferedReader(new FileReader("file1.txt"));
        BufferedReader reader2 = new BufferedReader(new FileReader("file2.txt"));

        // Step 4: Write to merged.txt
        BufferedWriter writer = new BufferedWriter(new FileWriter("merged.txt"));

        String line1, line2;
        while (true) {
            line1 = reader1.readLine();
            line2 = reader2.readLine();

            if (line1 == null && line2 == null) break;

            if (line1 != null) writer.write(line1 + "\n");
            if (line2 != null) writer.write(line2 + "\n");
        }

        // Step 5: Close all resources
        reader1.close();
        reader2.close();
        writer.close();

        System.out.println("Merge completed successfully!");
    }
}