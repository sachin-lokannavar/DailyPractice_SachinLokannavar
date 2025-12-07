import java.util.*;

public class ListMethodsDemo {
    public static void main(String[] args) {
        // Creating a list
        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry", "Date", "orange"));

        
        fruits.add("Elderberry");
        System.out.println("After add: " + fruits);

        
        fruits.add(2, "Blueberry");
        System.out.println("After add at index: " + fruits);

        
        fruits.remove(1);
        System.out.println("After remove by index: " + fruits);

        
        fruits.remove("Date");
        System.out.println("After remove by object: " + fruits);

       
        String fruit = fruits.get(0);
        System.out.println("Element at index 0: " + fruit);

        
        fruits.set(1, "Blackberry");
        System.out.println("After set: " + fruits);

       
        System.out.println("Contains 'Cherry'? " + fruits.contains("Cherry"));

        
        System.out.println("Index of 'Cherry': " + fruits.indexOf("Cherry"));

      
        System.out.println("Size of list: " + fruits.size());

        System.out.println("Is list empty? " + fruits.isEmpty());

        
        fruits.clear();
        System.out.println("After clear: " + fruits);
    }
}