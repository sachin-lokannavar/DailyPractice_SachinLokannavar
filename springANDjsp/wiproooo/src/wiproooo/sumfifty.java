package wiproooo;

import java.util.Scanner;

public class sumfifty {
    public static void main(String[] args) {
        int n = 50;
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }
}
