import java.util.*;

public class SetMethodsDemo {
    public static void main(String[] args) {
        // Creating a HashSet
        Set<String> fruits = new HashSet<>();

        // 1. add() - Adds elements to the set
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Apple"); // Duplicate, will be ignored
        System.out.println("After add: " + fruits);

        // 2. remove() - Removes a specific element
        fruits.remove("Banana");
        System.out.println("After remove: " + fruits);

        // 3. contains() - Checks if an element exists
        System.out.println("Contains 'Cherry'? " + fruits.contains("Cherry"));

        // 4. size() - Returns the number of elements
        System.out.println("Size of set: " + fruits.size());

        // 5. isEmpty() - Checks if the set is empty
        System.out.println("Is set empty? " + fruits.isEmpty());

        // 6. clear() - Removes all elements
        fruits.clear();
        System.out.println("After clear: " + fruits);

        // 7. addAll() - Adds all elements from another collection
        Set<String> set1 = new HashSet<>(Arrays.asList("Mango", "Orange"));
        Set<String> set2 = new HashSet<>(Arrays.asList("Orange", "Pineapple"));
        set1.addAll(set2);
        System.out.println("After addAll: " + set1);

        // 8. retainAll() - Keeps only common elements
        set1.retainAll(Collections.singleton("Orange"));
        System.out.println("After retainAll: " + set1);

        // 9. removeAll() - Removes all matching elements
        set1.removeAll(Collections.singleton("Orange"));
        System.out.println("After removeAll: " + set1);

        // 10. iterator() - Iterate through the set
        Set<Integer> numbers = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        System.out.print("Iterating set: ");
        for (Integer num : numbers) {
            System.out.print(num + " ");
        }
    }
}