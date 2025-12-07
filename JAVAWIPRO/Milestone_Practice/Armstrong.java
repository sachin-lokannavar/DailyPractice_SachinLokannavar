class Armstrong {
    /**
     * Checks if a number is an Armstrong number.
     * An Armstrong number is equal to the sum of its own digits 
     * each raised to the power of the number of digits.
     */
    private static boolean isArmstrong(int n) {
        if (n < 0) return false;
        
        int originalNumber = n;
        String numString = String.valueOf(n);
        int numberOfDigits = numString.length();
        long sum = 0; // Use long to prevent potential overflow for larger numbers

        // Iterate through the digits
        for (int i = 0; i < numberOfDigits; i++) {
            // Get the digit (using String.charAt(i) or by repeated modulo 10 operations)
            // Using the string is clearer for getting the power.
            int digit = Character.getNumericValue(numString.charAt(i));
            
            // Add the digit raised to the power of the number of digits
            sum += Math.pow(digit, numberOfDigits);
        }

        // If the sum equals the original number, it's an Armstrong number
        return sum == originalNumber;
    }

    public static void main(String[] args) {
        System.out.println("Armstrong Numbers between 1 and 10,000:");
        
        // We only need to check numbers up to 9999 since the range is 1 to 10,000.
        for (int i = 1; i < 10000; i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }
}