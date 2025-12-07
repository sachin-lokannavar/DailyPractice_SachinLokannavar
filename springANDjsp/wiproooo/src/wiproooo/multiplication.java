package wiproooo;

import java.util.Scanner;

public class multiplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp;
	for (int i=1; i>0; i++) {
		temp = i;
		n = temp * n;
	}System.out.println("table is" + n);

	}

}
