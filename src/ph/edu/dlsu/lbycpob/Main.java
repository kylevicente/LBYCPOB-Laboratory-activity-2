package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

import ph.edu.dlsu.lbycpob.shapes2d.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== Geometry Calculator =====");
            System.out.println("1. Square");
            System.out.println("2. Rectangle");
            System.out.println("3. Circle");
            System.out.println("4. Ellipse");
            System.out.println("5. Triangle");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    // Square
                    break;

                case 2:
                    // Rectangle
                    break;

                case 3:
                    // Circle
                    break;

                case 4:
                    // Ellipse
                    break;

                case 5:
                    // Triangle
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