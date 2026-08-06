package ph.edu.dlsu.lbycpob.solids3d;

public class Cone {

    private double radius;
    private double height;

    // Default constructor
    public Cone() {
        this(1.0, 1.0);
    }

    // Parameterized constructor
    public Cone(double radius, double height) {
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

    // Slant height
    public double calculateSlantHeight() {
        return Math.sqrt((radius * radius) + (height * height));
    }

    // Surface Area
    public double calculateSurfaceArea() {
        return Math.PI * radius * (radius + calculateSlantHeight());
    }

    // Volume
    public double calculateVolume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Cone =====");
        System.out.println("Radius: " + radius);
        System.out.println("Height: " + height);
        System.out.println("Slant Height: " + calculateSlantHeight());
        System.out.println("Surface Area: " + calculateSurfaceArea());
        System.out.println("Volume: " + calculateVolume());

    }

}