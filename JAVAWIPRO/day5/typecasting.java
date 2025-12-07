public class typecasting {
    
    /*
    public static void main(String[] args) {
        int a = 10;
        int b = (int) a;
        System.out.println("A is: " + a);
        System.out.println("B is : " + b); 
    }
    */
    //downcasting
    public static void main(String[] args) {
         double d = 99.99;
        float f = (float) d;
        long l = (long) f;
        int i = (int) l;

        System.out.println("\nExplicit Type Casting:");
        System.out.println("double to float: " + f);
        System.out.println("float to long: " + l);
        System.out.println("long to int: " + i);
    }
}
