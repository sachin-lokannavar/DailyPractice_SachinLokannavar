// Box.java
class Box {
    private Object item;

    // Store an item in the box
    public void setItem(Object item) {
        this.item = item;
    }


    public Object getItem() {
        return item;
    }
}

// TestBox.java
public class TestBox {
    public static void main(String[] args) {
        // Box for Integer
        Box intBox = new Box();
        intBox.setItem(123);  // Autoboxing to Integer
        int intValue = (Integer) intBox.getItem();  // Downcasting
        System.out.println("Integer value: " + intValue);

        // Box for String
        Box strBox = new Box();
        strBox.setItem("Hello, Sachin!");
        String strValue = (String) strBox.getItem();  // Downcasting
        System.out.println("String value: " + strValue);

        // Box for Double
        Box dblBox = new Box();
        dblBox.setItem(99.99);  // Autoboxing to Double
        double dblValue = (Double) dblBox.getItem();  // Downcasting
        System.out.println("Double value: " + dblValue);
    }
}