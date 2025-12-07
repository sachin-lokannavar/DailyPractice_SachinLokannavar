// Box.java
class Box<T> {
    private T item;

    // Store an item in the box
    public void setItem(T item) {
        this.item = item;
    }

    // Retrieve the item from the box
    public T getItem() {
        return item;
    }
}

// TestBox.java
public class Test_Box {
    public static void main(String[] args) {
        // Box for Integer
        Box<Integer> intBox = new Box<>();
        intBox.setItem(100);
        System.out.println("Integer value: " + intBox.getItem());

        // Box for String
        Box<String> strBox = new Box<>();
        strBox.setItem("Hello, Sachin!");
        System.out.println("String value: " + strBox.getItem());

        // Box for Double
        Box<Double> dblBox = new Box<>();
        dblBox.setItem(99.99);
        System.out.println("Double value: " + dblBox.getItem());
    }
}