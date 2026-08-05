package ph.edu.dlsu.lbycpob.shapes2d;

public class Triangle {

    private double base;
    private double height;
    private double side1;
    private double side2;
    private boolean filled;

    // Default constructor
    public Triangle() {
        this(4.0, 3.0, 5.0, 5.0, true);
    }

    // Parameterized constructor
    public Triangle(double base, double height,
                    double side1, double side2,
                    boolean filled) {

        setBase(base);
        setHeight(height);
        setSide1(side1);
        setSide2(side2);

        this.filled = filled;
    }

    // Getter
    public double getBase() {
        return base;
    }

    // Setter
    public void setBase(double base) {
        if (base <= 0) {
            System.out.println("Error: Base must be positive.");
            return;
        }
        this.base = base;
    }

    // Getter
    public double getHeight() {
        return height;
    }

    // Setter
    public void setHeight(double height) {
        if (height <= 0) {
            System.out.println("Error: Height must be positive.");
            return;
        }
        this.height = height;
    }

    // Getter
    public double getSide1() {
        return side1;
    }

    // Setter
    public void setSide1(double side1) {
        if (side1 <= 0) {
            System.out.println("Error: Side 1 must be positive.");
            return;
        }
        this.side1 = side1;
    }

    // Getter
    public double getSide2() {
        return side2;
    }

    // Setter
    public void setSide2(double side2) {
        if (side2 <= 0) {
            System.out.println("Error: Side 2 must be positive.");
            return;
        }
        this.side2 = side2;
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
        return 0.5 * base * height;
    }

    // Calculate perimeter
    public double calculatePerimeter() {
        return base + side1 + side2;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Triangle =====");
        System.out.println("Base: " + base);
        System.out.println("Height: " + height);
        System.out.println("Side 1: " + side1);
        System.out.println("Side 2: " + side2);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

        System.out.println("\nASCII Display:");

        if (filled) {

            System.out.println("   *");
            System.out.println("  ***");
            System.out.println(" *****");
            System.out.println("*******");

        } else {

            System.out.println("   *");
            System.out.println("  * *");
            System.out.println(" *   *");
            System.out.println("*******");

        }
    }
}