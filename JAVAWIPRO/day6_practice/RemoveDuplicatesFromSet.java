import java.util.*;

public class RemoveDuplicatesFromSet {
    public static void main(String[] args) {

        List<Integer> items = Arrays.asList(10, 30, 20, 20, 10, 30, 20, 40);

        // Convert list to set to remove duplicates
        Set<Integer> uniqueItems = new HashSet<>(items);

        // Print the set
        System.out.println("Unique items: " + uniqueItems);

    }
}