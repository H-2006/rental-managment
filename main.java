import service.RentalService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RentalService rentalService = new RentalService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Rental Management System ---");
            System.out.println("1. Add Property");
            System.out.println("2. Add Tenant");
            System.out.println("3. List Properties");
            System.out.println("4. List Tenants");
            System.out.println("5. Rent a Property");
            System.out.println("6. List Rentals");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    rentalService.addProperty();
                    break;
                case "2":
                    rentalService.addTenant();
                    break;
                case "3":
                    rentalService.listProperties();
                    break;
                case "4":
                    rentalService.listTenants();
                    break;
                case "5":
                    rentalService.rentProperty();
                    break;
                case "6":
                    rentalService.listRentals();
                    break;
                case "7":
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}
