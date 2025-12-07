package day8_practice;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;

public class FileOperations {
    public static void main(String[] args) throws IOException {
        // Step 0: Create example.txt if it doesn't exist
        File original = new File("example.txt");
        if (!original.exists()) {
            original.createNewFile();
            System.out.println("Created example.txt for testing.");
        }

        // Step 1: Rename
        File renamed = new File("renamed_example.txt");
        if (original.renameTo(renamed)) {
            System.out.println("Renamed to: " + renamed.getName());
        } else {
            System.out.println("Rename failed.");
            return;
        }

        // Step 2: Move
        Path source = renamed.toPath();
        Path targetDir = Paths.get("backup");
        Path moved = targetDir.resolve(renamed.getName());

        if (!Files.exists(targetDir)) {
            Files.createDirectory(targetDir);
            System.out.println(" Created backup directory.");
        }

        Files.move(source, moved, StandardCopyOption.REPLACE_EXISTING);
        System.out.println(" Moved to: " + moved);

        // Step 3: Copy
        Path copy = Paths.get("copied_example.txt");
        Files.copy(moved, copy, StandardCopyOption.REPLACE_EXISTING);
        System.out.println(" Copied to: " + copy);
    }
}