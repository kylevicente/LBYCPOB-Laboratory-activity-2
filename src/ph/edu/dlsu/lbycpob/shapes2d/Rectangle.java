package ph.edu.dlsu.lbycpob.shapes2d;

public class Rectangle {

    private double length;
    private double width;
    private boolean filled;

    // Default constructor
    public Rectangle() {
        this(1.0, 1.0, true);
    }

    // Parameterized constructor
    public Rectangle(double length, double width, boolean filled) {
        setLength(length);
        setWidth(width);
        this.filled = filled;
    }

    // Getter
    public double getLength() {
        return length;
    }

    // Setter
    public void setLength(double length) {
        if (length <= 0) {
            System.out.println("Error: Length must be positive.");
            return;
        }
        this.length = length;
    }

    // Getter
    public double getWidth() {
        return width;
    }

    // Setter
    public void setWidth(double width) {
        if (width <= 0) {
            System.out.println("Error: Width must be positive.");
            return;
        }
        this.width = width;
    }

    // Getter
    public boolean isFilled() {
        return filled;
    }

    // Setter
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // Calculate area
    public double calculateArea() {
        return length * width;
    }

    // Calculate perimeter
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Rectangle =====");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

        System.out.println("\nASCII Display:");

        if (filled) {

            System.out.println("******");
            System.out.println("******");
            System.out.println("******");

        } else {

            System.out.println("******");
            System.out.println("*    *");
            System.out.println("******");

        }
    }
}