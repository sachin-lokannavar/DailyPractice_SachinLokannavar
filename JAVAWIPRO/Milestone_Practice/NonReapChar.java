import java.util.LinkedHashMap;
import java.util.Map;

class NonReapChar {
    public static Character findFirstNonRepeatingChar(String str) {
        // Use LinkedHashMap to store character counts AND preserve insertion order
        Map<Character, Integer> charCounts = new LinkedHashMap<>();

        // 1. Count character frequencies
        for (char c : str.toCharArray()) {
            // Convert to lowercase for case-insensitive check (optional)
            char lowerC = Character.toLowerCase(c); 
            charCounts.put(lowerC, charCounts.getOrDefault(lowerC, 0) + 1);
        }

        // 2. Iterate through the LinkedHashMap (order is preserved)
        // The first entry with a count of 1 is the first non-repeating character.
        for (Map.Entry<Character, Integer> entry : charCounts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        // If no non-repeating character is found
        return null;
    }

    public static void main(String[] args) {
        String test1 = "google"; // 'l' is the first non-repeating
        String test2 = "aabbccddeeff"; // All characters repeat

        System.out.println("First non-repeating char in 'google': " + findFirstNonRepeatingChar(test1)); // Output: l
        System.out.println("First non-repeating char in 'aabbccddeeff': " + findFirstNonRepeatingChar(test2)); // Output: null
    }
}