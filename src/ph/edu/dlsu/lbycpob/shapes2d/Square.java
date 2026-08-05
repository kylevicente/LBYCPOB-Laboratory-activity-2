package ph.edu.dlsu.lbycpob.shapes2d;

public class Square {

    private double side;
    private boolean filled;

    // Default constructor
    public Square() {
        this(1.0, true);
    }

    // Parameterized constructor
    public Square(double side, boolean filled) {
        setSide(side);
        this.filled = filled;
    }

    // Getter
    public double getSide() {
        return side;
    }

    // Setter
    public void setSide(double side) {
        if (side <= 0) {
            System.out.println("Error: Side must be positive.");
            return;
        }
        this.side = side;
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
        return side * side;
    }

    // Calculate perimeter
    public double calculatePerimeter() {
        return 4 * side;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Square =====");
        System.out.println("Side: " + side);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

        System.out.println("\nASCII Display:");

        if (filled) {

            System.out.println("****");
            System.out.println("****");
            System.out.println("****");
            System.out.println("****");

        } else {

            System.out.println("****");
            System.out.println("*  *");
            System.out.println("*  *");
            System.out.println("****");

        }
    }
}