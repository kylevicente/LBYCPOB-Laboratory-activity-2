package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

import ph.edu.dlsu.lbycpob.shapes2d.*;
import ph.edu.dlsu.lbycpob.solids3d.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== Geometry Calculator =====");
            System.out.println("2D Shapes");
            System.out.println("1. Square");
            System.out.println("2. Rectangle");
            System.out.println("3. Circle");
            System.out.println("4. Ellipse");
            System.out.println("5. Triangle\n");
            System.out.print("3D Solids");
            System.out.print("6. Cube");
            System.out.print("7. Cuboid");
            System.out.print("8. Sphere");
            System.out.print("9. Cone");
            System.out.print("10. Cylinder\n");
            System.out.println("11. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                //Square
                case 1:

                    System.out.print("Enter side: ");
                    double side = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean squareFilled = scanner.nextBoolean();

                    Square square = new Square(side, squareFilled);

                    square.displayInfo();

                    break;

                    //Rectangle
                case 2:

                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();

                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean rectangleFilled = scanner.nextBoolean();

                    Rectangle rectangle = new Rectangle(length, width, rectangleFilled);

                    rectangle.displayInfo();

                    break;

                    //Circle
                case 3:

                    System.out.print("Enter radius: ");
                    double radius = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean circleFilled = scanner.nextBoolean();

                    Circle circle = new Circle(radius, circleFilled);

                    circle.displayInfo();

                    break;

                    //Ellipse
                case 4:

                    System.out.print("Enter semi-major axis: ");
                    double semiMajor = scanner.nextDouble();

                    System.out.print("Enter semi-minor axis: ");
                    double semiMinor = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean ellipseFilled = scanner.nextBoolean();

                    Ellipse ellipse = new Ellipse(semiMajor, semiMinor, ellipseFilled);

                    ellipse.displayInfo();

                    break;

                    //Triangle
                case 5:

                    System.out.print("Enter base: ");
                    double base = scanner.nextDouble();

                    System.out.print("Enter height: ");
                    double height = scanner.nextDouble();

                    System.out.print("Enter side 1: ");
                    double side1 = scanner.nextDouble();

                    System.out.print("Enter side 2: ");
                    double side2 = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean triangleFilled = scanner.nextBoolean();

                    Triangle triangle = new Triangle(base, height, side1, side2, triangleFilled);

                    triangle.displayInfo();

                    break;

                case 6:
                    running = false;
                    System.out.println("Thank you for using the Geometry Calculator!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        }

        scanner.close();
    }
}