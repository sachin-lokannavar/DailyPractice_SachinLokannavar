public class WrapperDemo {
    public static void main(String[] args) {
        int a = 5;
        Integer aObj = Integer.valueOf(a);  // manual boxing
        System.out.println("Integer object: " + aObj);

        Double dObj = Double.valueOf(3.14);
        double d = dObj;  // unboxing
        System.out.println("Primitive double: " + d);
    }
}