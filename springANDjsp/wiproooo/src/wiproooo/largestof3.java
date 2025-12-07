package wiproooo;

import java.util.*;

public class largestof3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		int y = sc.nextInt();
		int z = sc.nextInt();
		
		if (x>y && x>z) {
			System.out.println(x + " is largest");
		}else if (y>x && y>z) {
			System.out.println(y + " is largest");
		}else if(z>x && z>y) {
			System.out.println(z + " is largest");
	}
	}
}
