package ph.edu.dlsu.lbycpob.shapes2d;

public class Circle {

    private double radius;
    private boolean filled;

    // Default constructor
    public Circle() {
        this(1.0, true);
    }

    // Parameterized constructor
    public Circle(double radius, boolean filled) {
        setRadius(radius);
        this.filled = filled;
    }

    // Getter
    public double getRadius() {
        return radius;
    }

    // Setter
    public void setRadius(double radius) {
        if (radius <= 0) {
            System.out.println("Error: Radius must be positive.");
            return;
        }
        this.radius = radius;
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
        return Math.PI * radius * radius;
    }

    // Calculate perimeter
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Circle =====");
        System.out.println("Radius: " + radius);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

        System.out.println("\nASCII Display:");

        if (filled) {

            System.out.println("  ***  ");
            System.out.println(" ***** ");
            System.out.println("*******");
            System.out.println(" ***** ");
            System.out.println("  ***  ");

        } else {

            System.out.println("  ***  ");
            System.out.println(" *   * ");
            System.out.println("*     *");
            System.out.println(" *   * ");
            System.out.println("  ***  ");

        }
    }
}