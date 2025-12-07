import java.util.*;

public class oops {

    public static void checkEvenOdd(int num){
       if(num%2==0){
        System.out.println("Even");
       }else {
        System.out.println("Odd");
       }
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        checkEvenOdd(num);

        
    }
}
