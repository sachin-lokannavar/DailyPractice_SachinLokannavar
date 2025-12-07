public class ArithemeticException {
    public static void main(String[] args) {
        try {
            int res = 10 / 0;
        } 
        catch (ArithmeticException e) {
            System.out.println("0 not allowed.");
        }
    }
}