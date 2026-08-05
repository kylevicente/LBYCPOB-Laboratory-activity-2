package ph.edu.dlsu.lbycpob.shapes2d;

public class Ellipse {

    private double semiMajorAxis;
    private double semiMinorAxis;
    private boolean filled;

    // Default constructor
    public Ellipse() {
        this(2.0, 1.0, true);
    }

    // Parameterized constructor
    public Ellipse(double semiMajorAxis, double semiMinorAxis, boolean filled) {
        setSemiMajorAxis(semiMajorAxis);
        setSemiMinorAxis(semiMinorAxis);
        this.filled = filled;
    }

    // Getter
    public double getSemiMajorAxis() {
        return semiMajorAxis;
    }

    // Setter
    public void setSemiMajorAxis(double semiMajorAxis) {
        if (semiMajorAxis <= 0) {
            System.out.println("Error: Semi-major axis must be positive.");
            return;
        }
        this.semiMajorAxis = semiMajorAxis;
    }

    // Getter
    public double getSemiMinorAxis() {
        return semiMinorAxis;
    }

    // Setter
    public void setSemiMinorAxis(double semiMinorAxis) {
        if (semiMinorAxis <= 0) {
            System.out.println("Error: Semi-minor axis must be positive.");
            return;
        }
        this.semiMinorAxis = semiMinorAxis;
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
        return Math.PI * semiMajorAxis * semiMinorAxis;
    }

    // Calculate perimeter (Ramanujan approximation)
    public double calculatePerimeter() {
        double h = Math.pow(semiMajorAxis - semiMinorAxis, 2)
                / Math.pow(semiMajorAxis + semiMinorAxis, 2);

        return Math.PI * (semiMajorAxis + semiMinorAxis)
                * (1 + (3 * h) / (10 + Math.sqrt(4 - 3 * h)));
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Ellipse =====");
        System.out.println("Semi-major Axis: " + semiMajorAxis);
        System.out.println("Semi-minor Axis: " + semiMinorAxis);
        System.out.println("Filled: " + filled);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

        System.out.println("\nASCII Display:");

        if (filled) {

            System.out.println("   *****   ");
            System.out.println(" ********* ");
            System.out.println("***********");
            System.out.println(" ********* ");
            System.out.println("   *****   ");

        } else {

            System.out.println("   *****   ");
            System.out.println(" **     ** ");
            System.out.println("*         *");
            System.out.println(" **     ** ");
            System.out.println("   *****   ");

        }
    }
}