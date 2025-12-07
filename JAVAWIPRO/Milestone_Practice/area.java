abstract class Shape {
    /**
     * Abstract method to be overridden by subclasses to compute the area.
     */
    abstract double area();
}

// Circle.java
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

// Rectangle.java
class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

// Main class to test
class area {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(10.0, 4.0);

        System.out.println("Area of Circle: " + circle.area());       // Output: 78.5398...
        System.out.println("Area of Rectangle: " + rectangle.area()); // Output: 40.0
    }
}