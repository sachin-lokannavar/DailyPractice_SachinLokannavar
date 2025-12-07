import java.util.*;

public class SecondLargestInSet {
    public static void main(String[] args) {
        // Sample set of integers
        Set<Integer> numbers = new HashSet<>(Arrays.asList(10, 20, 30, 40, 50));

        List<Integer> sortedList = new ArrayList<>(numbers);
        Collections.sort(sortedList, Collections.reverseOrder());

        
        if (sortedList.size() < 2) {
            System.out.println("Not enough elements to find second largest.");
        } else {
            System.out.println("Second largest number: " + sortedList.get(1));
        }
    }
}