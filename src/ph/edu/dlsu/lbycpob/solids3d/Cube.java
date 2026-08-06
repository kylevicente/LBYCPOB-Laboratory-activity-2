package ph.edu.dlsu.lbycpob.solids3d;

public class Cube {

    private double side;

    // Default constructor
    public Cube() {
        this(1.0);
    }

    // Parameterized constructor
    public Cube(double side) {
        setSide(side);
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

    // Surface Area
    public double calculateSurfaceArea() {
        return 6 * side * side;
    }

    // Volume
    public double calculateVolume() {
        return side * side * side;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Cube =====");
        System.out.println("Side: " + side);
        System.out.println("Surface Area: " + calculateSurfaceArea());
        System.out.println("Volume: " + calculateVolume());

    }

}