package wiproooo;

import java.util.Scanner;

public class conditional_statement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("HEllo Wipro");
		Scanner sc = new Scanner(System.in);
		int score = sc.nextInt();
		
		if (score > 80) {
			System.out.println("excellent");
			
		}else if (score > 60) {
			System.out.println("Good");
			
		}else if(score > 40) {
			System.out.println("Avg");
			
		}else if (score < 40){
			
			System.out.println("Poor");
			
		}

		
}
	

}
