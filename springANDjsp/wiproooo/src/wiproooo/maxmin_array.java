package wiproooo;

import java.util.Scanner;

public class maxmin_array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] n = {45,22,89,11,77,56};
		
		int max = n[0];
		int min = n[0];
		for (int i =0; i<n.length; i++) {
			if (n[i]>max) {
				max = n[i];
			}else if(n[i]<min) {
				min = n[i];
			}
		}System.out.println("Max number is:" + max);
		 System.out.println("Min number is:" + min);
	}

}
