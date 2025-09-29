import java.util.Scanner;

public class FuelCost {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double gallonsInTank, fuelEfficiency, pricePerGallon;

        // Input validation for gallons of gas in the tank
        do {
            System.out.print("Enter the number of gallons of gas in the tank: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next(); // Clear the invalid input
            }
            gallonsInTank = scanner.nextDouble();
            if (gallonsInTank <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (gallonsInTank <= 0);

        // Input validation for fuel efficiency in miles per gallon
        do {
            System.out.print("Enter the fuel efficiency in miles per gallon: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next(); // Clear the invalid input
            }
            fuelEfficiency = scanner.nextDouble();
            if (fuelEfficiency <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (fuelEfficiency <= 0);

        // Input validation for price per gallon
        do {
            System.out.print("Enter the price of gas per gallon: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next(); // Clear the invalid input
            }
            pricePerGallon = scanner.nextDouble();
            if (pricePerGallon <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (pricePerGallon <= 0);

        // Calculate cost to drive 100 miles
        double costPer100Miles = (100 / fuelEfficiency) * pricePerGallon;

        // Calculate how far the car can go with gas in the tank
        double distanceWithFullTank = gallonsInTank * fuelEfficiency;

        // Display results
        System.out.printf("The cost to drive 100 miles is: $%.2f%n", costPer100Miles);
        System.out.printf("The car can travel %.2f miles with the gas in the tank.%n", distanceWithFullTank);

        scanner.close();
    }
}
