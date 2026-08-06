package ph.edu.dlsu.lbycpob.solids3d;

public class Sphere {

    private double radius;

    // Default constructor
    public Sphere() {
        this(1.0);
    }

    // Parameterized constructor
    public Sphere(double radius) {
        setRadius(radius);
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

    // Calculate surface area
    public double calculateSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    // Calculate volume
    public double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Sphere =====");
        System.out.println("Radius: " + radius);
        System.out.println("Surface Area: " + calculateSurfaceArea());
        System.out.println("Volume: " + calculateVolume());

    }

}