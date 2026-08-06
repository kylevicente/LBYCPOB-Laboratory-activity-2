package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

import ph.edu.dlsu.lbycpob.shapes2d.*;
import ph.edu.dlsu.lbycpob.solids3d.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n====================================");
            System.out.println("       GEOMETRY CALCULATOR");
            System.out.println("====================================");
            System.out.println("1. 2D Shapes");
            System.out.println("2. 3D Solids");
            System.out.println("3. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    show2DMenu(scanner);
                    break;

                case 2:
                    show3DMenu(scanner);
                    break;

                case 3:
                    running = false;
                    System.out.println("\nThank you for using the Geometry Calculator!");
                    break;

                default:
                    System.out.println("\nInvalid choice!");
            }

        }

        scanner.close();
    }

    public static void show2DMenu(Scanner scanner) {

        boolean back = false;

        while (!back) {

            System.out.println("\n==============================");
            System.out.println("         2D SHAPES");
            System.out.println("==============================");
            System.out.println("1. Square");
            System.out.println("2. Rectangle");
            System.out.println("3. Circle");
            System.out.println("4. Ellipse");
            System.out.println("5. Triangle");
            System.out.println("6. Back");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter side: ");
                    double side = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean squareFilled = scanner.nextBoolean();

                    Square square = new Square(side, squareFilled);

                    square.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 2:

                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();

                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean rectangleFilled = scanner.nextBoolean();

                    Rectangle rectangle = new Rectangle(length, width, rectangleFilled);

                    rectangle.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 3:

                    System.out.print("Enter radius: ");
                    double radius = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean circleFilled = scanner.nextBoolean();

                    Circle circle = new Circle(radius, circleFilled);

                    circle.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 4:

                    System.out.print("Enter semi-major axis: ");
                    double semiMajor = scanner.nextDouble();

                    System.out.print("Enter semi-minor axis: ");
                    double semiMinor = scanner.nextDouble();

                    System.out.print("Filled? (true/false): ");
                    boolean ellipseFilled = scanner.nextBoolean();

                    Ellipse ellipse = new Ellipse(semiMajor, semiMinor, ellipseFilled);

                    ellipse.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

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
                    pressEnterToContinue(scanner);
                    break;

                case 6:
                    back = true;
                    break;

                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    public static void show3DMenu(Scanner scanner) {

        boolean back = false;

        while (!back) {

            System.out.println("\n==============================");
            System.out.println("         3D SOLIDS");
            System.out.println("==============================");
            System.out.println("1. Cube");
            System.out.println("2. Cuboid");
            System.out.println("3. Sphere");
            System.out.println("4. Cone");
            System.out.println("5. Cylinder");
            System.out.println("6. Back");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter side: ");
                    double side = scanner.nextDouble();

                    Cube cube = new Cube(side);

                    cube.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 2:

                    System.out.print("Enter length: ");
                    double length = scanner.nextDouble();

                    System.out.print("Enter width: ");
                    double width = scanner.nextDouble();

                    System.out.print("Enter height: ");
                    double height = scanner.nextDouble();

                    Cuboid cuboid = new Cuboid(length, width, height);

                    cuboid.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 3:

                    System.out.print("Enter radius: ");
                    double radius = scanner.nextDouble();

                    Sphere sphere = new Sphere(radius);

                    sphere.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 4:

                    System.out.print("Enter radius: ");
                    double coneRadius = scanner.nextDouble();

                    System.out.print("Enter height: ");
                    double coneHeight = scanner.nextDouble();

                    Cone cone = new Cone(coneRadius, coneHeight);

                    cone.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 5:

                    System.out.print("Enter radius: ");
                    double cylinderRadius = scanner.nextDouble();

                    System.out.print("Enter height: ");
                    double cylinderHeight = scanner.nextDouble();

                    Cylinder cylinder = new Cylinder(cylinderRadius, cylinderHeight);

                    cylinder.displayInfo();
                    pressEnterToContinue(scanner);
                    break;

                case 6:
                    back = true;
                    break;

                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    public static void pressEnterToContinue(Scanner scanner) {

        System.out.println("\nPress ENTER to continue...");

        scanner.nextLine();
        scanner.nextLine();
    }
}