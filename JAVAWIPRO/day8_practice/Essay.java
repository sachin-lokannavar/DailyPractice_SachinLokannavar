package day8_practice;
import java.io.*;

public class Essay {
    public static void main(String[] args) throws IOException {
        // Step 1: Create essay.txt with multiple lines
        FileWriter essayWriter = new FileWriter("essay.txt");
        essayWriter.write("Java is a powerful programming language.\n");
        essayWriter.write("It is widely used in enterprise applications.\n");
        essayWriter.write("File handling is an important concept in Java.\n");
        essayWriter.close();

        // Step 2: Read essay.txt line by line and count words
        BufferedReader reader = new BufferedReader(new FileReader("essay.txt"));
        int lineCount = 0;
        int wordCount = 0;
        String line;

        while ((line = reader.readLine()) != null) {
            lineCount++;
            String[] words = line.trim().split("\\s+");
            wordCount += words.length;
        }
        reader.close();

        // Step 3: Write report to report.txt
        FileWriter reportWriter = new FileWriter("report.txt");
        reportWriter.write("Total number of lines: " + lineCount + "\n");
        reportWriter.write("Total number of words: " + wordCount + "\n");
        reportWriter.write("A\n");
        reportWriter.close();

        // Step 4: Final message
        System.out.println("Report generated successfully!");
    }
}

