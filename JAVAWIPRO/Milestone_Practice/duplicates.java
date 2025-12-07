import java.util.*;
class DuplicateRemover {
    public static List<Integer> removeDuplicates(List<Integer> listWithDuplicates) {
        // 1. Using LinkedHashSet (Traditional and often most efficient)
        // A LinkedHashSet maintains insertion order and only stores unique elements.
        Set<Integer> setWithoutDuplicates = new LinkedHashSet<>(listWithDuplicates);
        
        // Convert the set back to an ArrayList (or return the set if a List isn't strictly required)
        return new ArrayList<>(setWithoutDuplicates);
        
        /* // Alternative: Using Java Streams (More modern, but can be slightly less performant)
        return listWithDuplicates.stream()
            .distinct() // Keeps only the first occurrence of each element
            .collect(Collectors.toList());
        */
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 40, 20, 50, 40);
        List<Integer> uniqueNumbers = removeDuplicates(numbers);
        
        System.out.println("Original List: " + numbers);
        System.out.println("List without Duplicates (Order Preserved): " + uniqueNumbers); 
        // Output: [10, 20, 30, 40, 50]
    }
}