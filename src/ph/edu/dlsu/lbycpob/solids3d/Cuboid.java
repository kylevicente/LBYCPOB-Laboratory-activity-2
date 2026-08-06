package ph.edu.dlsu.lbycpob.solids3d;

public class Cuboid {

    private double length;
    private double width;
    private double height;

    // Default constructor
    public Cuboid() {
        this(1.0, 1.0, 1.0);
    }

    // Parameterized constructor
    public Cuboid(double length, double width, double height) {
        setLength(length);
        setWidth(width);
        setHeight(height);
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
        return 2 * ((length * width) + (length * height) + (width * height));
    }

    // Calculate volume
    public double calculateVolume() {
        return length * width * height;
    }

    // Display information
    public void displayInfo() {

        System.out.println("\n===== Cuboid =====");
        System.out.println("Length: " + length);
        System.out.println("Width : " + width);
        System.out.println("Height: " + height);
        System.out.println("Surface Area: " + calculateSurfaceArea());
        System.out.println("Volume: " + calculateVolume());

    }

}