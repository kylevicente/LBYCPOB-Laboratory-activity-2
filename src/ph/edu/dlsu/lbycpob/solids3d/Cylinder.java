package ph.edu.dlsu.lbycpob.solids3d;

public class Cylinder {

    private double radius;
    private double height;

    // Default constructor
    public Cylinder() {
        this(1.0, 1.0);
    }

    // Parameterized constructor
    public Cylinder(double radius, double height) {
        setRadius(radius);
        setHeight(height);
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

    // Calculate surface area
    public double calculateSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    // Calculate volume
    public double calculateVolume() {
        return Math.PI * radius * radius * height;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Cylinder =====");
        System.out.println("Radius: " + radius);
        System.out.println("Height: " + height);
        System.out.println("Surface Area: " + calculateSurfaceArea());
        System.out.println("Volume: " + calculateVolume());

    }

}