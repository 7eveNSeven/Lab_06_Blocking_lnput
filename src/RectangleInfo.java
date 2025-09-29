import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double width, height;

        // Input validation for width of the rectangle
        do {
            System.out.print("Enter the width of the rectangle: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
            }
            width = scanner.nextDouble();
            if (width <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (width <= 0);

        // Input validation for height of the rectangle
        do {
            System.out.print("Enter the height of the rectangle: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
            }
            height = scanner.nextDouble();
            if (height <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (height <= 0);

        // Calculate area
        double area = width * height;

        // Calculate perimeter
        double perimeter = 2 * (width + height);

        // Calculate diagonal using the Pythagorean theorem
        double diagonal = Math.sqrt((width * width) + (height * height));

        // Display results
        System.out.printf("Area of the rectangle: %.2f%n", area);
        System.out.printf("Perimeter of the rectangle: %.2f%n", perimeter);
        System.out.printf("Length of the diagonal: %.2f%n", diagonal);
    }
}
