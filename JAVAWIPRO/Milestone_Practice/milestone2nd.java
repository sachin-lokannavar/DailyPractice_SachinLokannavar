/**
 * A utility class to perform various manipulations on strings and arrays
 * based on user's choice from a menu.
 */
class MixedStringArrayManipulation {

    public static void main(String[] args) {

        int choice;
        Scanner scanner = new Scanner(System.in);

        // Print the menu
        System.out.println("Base Program");
        System.out.println("1. Modified string (Replace 3rd char with _)");
        System.out.println("2. Alternately merged array");
        System.out.println("3. Reversed character string");
        System.out.println("4. Contains digits");
        System.out.println("0. Exit");

        do {
            System.out.println("\nEnter your choice:");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline left-over by nextInt()

            switch (choice) {
                case 1:
                    // 1. Replace every third character in the first string with an underscore
                    System.out.println("Enter the string:");
                    String str1 = scanner.nextLine(); // Read input for this case
                    String modifiedString = replaceEveryThirdCharacter(str1);
                    System.out.println("Modified string: " + modifiedString);
                    break;

                case 2:
                    // 2. Alternate merging elements from two arrays into a new array
                    System.out.println("Enter the length of the arrays:");
                    int n = scanner.nextInt();
                    int[] array1 = new int[n];
                    int[] array2 = new int[n];

                    System.out.println("Enter " + n + " elements for array 1 (space-separated):");
                    for (int i = 0; i < n; i++) {
                        array1[i] = scanner.nextInt();
                    }

                    System.out.println("Enter " + n + " elements for array 2 (space-separated):");
                    for (int i = 0; i < n; i++) {
                        array2[i] = scanner.nextInt();
                    }

                    int[] mergedArray = alternateMerge(array1, array2);
                    System.out.print("Alternately merged array: ");
                    printArray(mergedArray);
                    break;

                case 3:
                    // 3. Reverse the characters of the string
                    System.out.println("Enter the String:");
                    String str3 = scanner.nextLine(); // Read input for this case
                    String reversedWordString = reverseString(str3);
                    System.out.println("Reversed word string: " + reversedWordString);
                    break;

                case 4:
                    // 4. Check if the string contains any digits
                    System.out.println("Enter the String:");
                    String str4 = scanner.nextLine(); // Read input for this case
                    boolean containsDigits = checkIfContainsDigits(str4);
                    System.out.println("Contains digits: " + containsDigits);
                    break;

                case 0:
                    System.out.println("Exiting program.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Please enter the correct input (0-4)");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    /**
     * 1. Replaces every third character in a string with an underscore.
     *
     * @param str The input string.
     * @return The modified string.
     */
    public static String replaceEveryThirdCharacter(String str) {
        char[] charArray = str.toCharArray();
        // Start at index 2 (the 3rd character) and increment by 3
        for (int i = 2; i < charArray.length; i += 3) {
            charArray[i] = '_';
        }
        return new String(charArray);
    }

    /**
     * 2. Alternately merges elements from two arrays into a new array.
     * Assumes both arrays are of the same length.
     *
     * @param array1 The first array.
     * @param array2 The second array.
     * @return The new merged array.
     */
    public static int[] alternateMerge(int[] array1, int[] array2) {
        int len = array1.length;
        int[] mergedArray = new int[len * 2];

        for (int i = 0; i < len; i++) {
            mergedArray[i * 2] = array1[i];     // Even indices
            mergedArray[i * 2 + 1] = array2[i]; // Odd indices
        }
        return mergedArray;
    }

    /**
     * 3. Reverses the characters of a string.
     *
     * @param str The input string.
     * @return The string with reversed characters.
     */
    public static String reverseString(String str) {
        // Using StringBuilder is the most efficient way to reverse a string in Java
        return new StringBuilder(str).reverse().toString();
    }

    /**
     * 4. Checks if the given string contains any digit (0-9).
     *
     * @param str The input string.
     * @return true if a digit is found, false otherwise.
     */
    public static boolean checkIfContainsDigits(String str) {
        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                return true; // Found a digit
            }
        }
        return false; // No digits found
    }

    /**
     * Helper function to print an array's elements on a single line.
     *
     * @param arr The array to print.
     */
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println(); // Add a newline at the end
    }
}