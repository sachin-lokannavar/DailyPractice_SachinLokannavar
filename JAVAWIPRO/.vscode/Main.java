public class Main {
    public static void main(String[] args) {
       try{
           int[] arr= new int[8];
           int res = arr[9];
       } catch (Exception e) {
           System.out.println("Exception occured: "+e.getMessage());
       }
    }
}