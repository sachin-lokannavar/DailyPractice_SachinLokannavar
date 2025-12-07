package wiproooo;

import java.util.Scanner;

public class leap_year {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				Scanner sc = new Scanner(System.in);
				int days = sc.nextInt();
				
				if (days ==366) {
					System.out.println("IT IS A LEAP YEAR");
				} else if(days == 355){
					System.out.println("NOT A LEAP YEAR");
				}
	}

}
