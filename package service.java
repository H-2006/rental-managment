package service;

import model.Property;
import model.Tenant;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RentalService {
    private List<Property> properties = new ArrayList<>();
    private List<Tenant> tenants = new ArrayList<>();
    private List<String> rentals = new ArrayList<>(); // Simple rental record strings

    private Scanner scanner = new Scanner(System.in);

    public void addProperty() {
        System.out.print("Enter Property ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Property Address: ");
        String address = scanner.nextLine();

        Property property = new Property(id, address);
        properties.add(property);
        System.out.println("Property added.");
    }

    public void addTenant() {
        System.out.print("Enter Tenant ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Tenant Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Tenant Phone: ");
        String phone = scanner.nextLine();

        Tenant tenant = new Tenant(id, name, phone);
        tenants.add(tenant);
        System.out.println("Tenant added.");
    }

    public void listProperties() {
        if (properties.isEmpty()) {
            System.out.println("No properties available.");
            return;
        }
        System.out.println("Properties:");
        for (Property p : properties) {
            System.out.println(p);
        }
    }

    public void listTenants() {
        if (tenants.isEmpty()) {
            System.out.println("No tenants registered.");
            return;
        }
        System.out.println("Tenants:");
        for (Tenant t : tenants) {
            System.out.println(t);
        }
    }

    public void rentProperty() {
        System.out.print("Enter Tenant ID: ");
        int tenantId = Integer.parseInt(scanner.nextLine());
        Tenant tenant = null;
        for (Tenant t : tenants) {
            if (t.getId() == tenantId) {
                tenant = t;
                break;
            }
        }
        if (tenant == null) {
            System.out.println("Tenant not found.");
            return;
        }

        System.out.print("Enter Property ID to rent: ");
        int propertyId = Integer.parseInt(scanner.nextLine());
        Property property = null;
        for (Property p : properties) {
            if (p.getId() == propertyId) {
                property = p;
                break;
            }
        }
        if (property == null) {
            System.out.println("Property not found.");
            return;
        }

        if (property.isRented()) {
            System.out.println("Property already rented.");
            return;
        }

        property.setRented(true);
        rentals.add("Tenant " + tenant.getName() + " rented property " + property.getAddress());
        System.out.println("Property rented successfully.");
    }

    public void listRentals() {
        if (rentals.isEmpty()) {
            System.out.println("No rentals yet.");
            return;
        }
        System.out.println("Rentals:");
        for (String r : rentals) {
            System.out.println(r);
        }
    }
}
