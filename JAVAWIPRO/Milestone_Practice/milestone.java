import java.util.*;

class ArrayString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        String str;

        do {
            System.out.println("-----Menu-----");
            System.out.println("1. Is Palindrome");
            System.out.println("2. Merge and Primes in array");
            System.out.println("3. String with replaced consonants");
            System.out.println("4. Longest Prime and Vowel Count");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the String");
                    str = scanner.next();
                    boolean isPalindrome = checkPalindrome(str);
                    System.out.println("Is Palindrome: " + (isPalindrome ? "Yes" : "No"));
                    break;

                case 2:
                    System.out.println("Enter the length of the array");
                    int len = scanner.nextInt(); // ✅ Declare len inside case
                    int[] arr1 = new int[len];
                    int[] arr2 = new int[len];
                    System.out.println("Enter " + len + " elements for first array:");
                    for (int i = 0; i < len; i++)
                        arr1[i] = scanner.nextInt();
                    System.out.println("Enter " + len + " elements for second array:");
                    for (int i = 0; i < len; i++)
                        arr2[i] = scanner.nextInt();
                    int[] primes = extractPrimes(arr1, arr2);
                    System.out.print("Primes in array: ");
                    printArray(primes);
                    break;

                case 3:
                    System.out.println("Enter the String");
                    scanner.nextLine(); // consume newline
                    str = scanner.nextLine();
                    String replacedString = replaceConsonants(str);
                    System.out.println("String with replaced consonants: " + replacedString);
                    break;

                case 4:
                    System.out.println("Enter the length of the array");
                    int n = scanner.nextInt();
                    int[] primeArray = new int[n];
                    System.out.println("Enter " + n + " elements:");
                    for (int i = 0; i < n; i++)
                        primeArray[i] = scanner.nextInt();
                    System.out.println("Enter the String");
                    scanner.nextLine();
                    str = scanner.nextLine();
                    int largestPrime = findLargestPrime(primeArray);
                    int vowelCount = countVowels(str);
                    System.out.println("Largest Prime: " + largestPrime + ", Vowel Count: " + vowelCount);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Please enter the correct input, it is not available in the menu options.");
                    break;
            }

        } while (choice != 0);

        scanner.close();
    }

    // Function to extract prime numbers from two arrays
    public static int[] extractPrimes(int[] arr1, int[] arr2) {
        List<Integer> primesList = new ArrayList<>();
        for (int num : arr1) {
            if (isPrime(num))
                primesList.add(num);
        }
        for (int num : arr2) {
            if (isPrime(num))
                primesList.add(num);
        }
        int[] primes = new int[primesList.size()];
        for (int i = 0; i < primesList.size(); i++)
            primes[i] = primesList.get(i);
        return primes;
    }

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Function to replace consonants with their preceding character
    public static String replaceConsonants(String str) {
        StringBuilder result = new StringBuilder();
        for (char c : str.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) != -1)
                result.append(c);
            else if (Character.isLetter(c))
                result.append((char) (c - 1));
            else
                result.append(c);
        }
        return result.toString();
    }

    // Function to find the largest prime in an array
    public static int findLargestPrime(int[] primes) {
        int maxPrime = -1;
        for (int num : primes) {
            if (isPrime(num) && num > maxPrime)
                maxPrime = num;
        }
        return maxPrime;
    }

    // Function to count vowels in a string
    public static int countVowels(String str) {
        int count = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1)
                count++;
        }
        return count;
    }

    // Function to check if a string is a palindrome
    public static boolean checkPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - 1 - i))
                return false;
        }
        return true;
    }

    // Helper function to print array
    public static void printArray(int[] arr) {
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();
    }
}