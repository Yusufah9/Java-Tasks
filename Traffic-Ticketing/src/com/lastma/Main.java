package com.lastma;

import com.lastma.controllers.DriverController;
import com.lastma.controllers.OfficerController;
import com.lastma.controllers.TicketController;
import com.lastma.controllers.VehicleController;
import com.lastma.data.models.Driver;
import com.lastma.data.models.Officer;
import com.lastma.data.models.Vehicle;
import com.lastma.data.models.VehicleType;
import com.lastma.data.models.ViolationType;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.PayTicketRequest;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.dtos.responses.IssueTicketResponse;
import com.lastma.dtos.responses.PayTicketResponse;
import com.lastma.dtos.responses.RegisterDriverResponse;
import com.lastma.dtos.responses.RegisterOfficerResponse;
import com.lastma.dtos.responses.RegisterVehicleResponse;
import com.lastma.dtos.responses.TicketResponse;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DriverController driverController = new DriverController();
    private static final VehicleController vehicleController = new VehicleController();
    private static final OfficerController officerController = new OfficerController();
    private static final TicketController ticketController = new TicketController();

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   WELCOME TO LASTMA TRAFFIC TICKETING SYSTEM     ");
        System.out.println("==================================================");

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = prompt("Select an option: ");

            switch (choice.trim()) {
                case "1":
                    handleRegisterDriver();
                    break;
                case "2":
                    handleRegisterVehicle();
                    break;
                case "3":
                    handleRegisterOfficer();
                    break;
                case "4":
                    handleIssueTicket();
                    break;
                case "5":
                    handlePayTicket();
                    break;
                case "6":
                    handleViewTicketById();
                    break;
                case "7":
                    handleViewTicketsByPlate();
                    break;
                case "8":
                    handleViewTicketsByDriverId();
                    break;
                case "9":
                    handleViewAllTickets();
                    break;
                case "10":
                    handleViewUnpaidTickets();
                    break;
                case "11":
                    handleViewPaidTickets();
                    break;
                case "12":
                    handleViewAllDrivers();
                    break;
                case "13":
                    handleViewAllVehicles();
                    break;
                case "14":
                    handleViewAllOfficers();
                    break;
                case "15":
                    handleSeedSampleData();
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting LASTMA Traffic Ticketing System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose a valid menu number.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n---------------- MAIN MENU ----------------");
        System.out.println("1.  Register Driver");
        System.out.println("2.  Register Vehicle");
        System.out.println("3.  Register Officer");
        System.out.println("4.  Issue Traffic Ticket");
        System.out.println("5.  Pay for Ticket");
        System.out.println("6.  View Ticket by ID");
        System.out.println("7.  View Tickets by Plate Number");
        System.out.println("8.  View Tickets by Driver ID");
        System.out.println("9.  View All Tickets");
        System.out.println("10. View Unpaid Tickets");
        System.out.println("11. View Paid Tickets");
        System.out.println("12. View All Drivers");
        System.out.println("13. View All Vehicles");
        System.out.println("14. View All Officers");
        System.out.println("15. Load Sample Demo Data");
        System.out.println("0.  Exit");
        System.out.println("-------------------------------------------");
    }

    private static void handleRegisterDriver() {
        System.out.println("\n--- Register Driver ---");
        String name = prompt("Enter Driver Full Name: ");
        String licenseNumber = prompt("Enter Driver License Number (e.g. LAG-11223-CC): ");
        String phoneNumber = prompt("Enter Phone Number: ");
        String email = prompt("Enter Email: ");
        String address = prompt("Enter Residential Address: ");

        RegisterDriverRequest request = new RegisterDriverRequest(name, licenseNumber, phoneNumber, email, address);
        RegisterDriverResponse response = driverController.registerDriver(request);

        System.out.println("\nResult: " + response.getMessage());
        if (response.getId() > 0) {
            System.out.println("Driver ID: " + response.getId());
            System.out.println("Name: " + response.getName());
            System.out.println("License: " + response.getLicenseNumber());
        }
    }

    private static void handleRegisterVehicle() {
        System.out.println("\n--- Register Vehicle ---");
        String plateNumber = prompt("Enter Vehicle Plate Number (e.g. KJA-123AA): ");
        String make = prompt("Enter Vehicle Make (e.g. Toyota): ");
        String model = prompt("Enter Vehicle Model (e.g. Corolla): ");
        String color = prompt("Enter Vehicle Color: ");

        System.out.println("Available Vehicle Types: CAR, BUS, TRUCK, MOTORCYCLE, TRICYCLE, SUV, VAN, OTHER");
        String typeStr = prompt("Enter Vehicle Type [CAR]: ");
        VehicleType vehicleType = VehicleType.CAR;
        if (!typeStr.trim().isEmpty()) {
            try {
                vehicleType = VehicleType.valueOf(typeStr.toUpperCase().trim());
            } catch (IllegalArgumentException exception) {
                System.out.println("Unknown vehicle type. Defaulting to CAR.");
            }
        }

        int driverId = promptInt("Enter Registered Driver ID: ");

        RegisterVehicleRequest request = new RegisterVehicleRequest(plateNumber, make, model, color, vehicleType, driverId);
        RegisterVehicleResponse response = vehicleController.registerVehicle(request);

        System.out.println("\nResult: " + response.getMessage());
        if (response.getId() > 0) {
            System.out.println("Vehicle ID: " + response.getId());
            System.out.println("Plate Number: " + response.getPlateNumber());
            System.out.println("Vehicle: " + response.getMake() + " " + response.getModel() + " (" + response.getVehicleType() + ")");
            System.out.println("Assigned Driver ID: " + response.getDriverId());
        }
    }

    private static void handleRegisterOfficer() {
        System.out.println("\n--- Register Officer ---");
        String name = prompt("Enter Officer Full Name: ");
        String badgeNumber = prompt("Enter Badge Number (e.g. LST-9001): ");
        String phoneNumber = prompt("Enter Phone Number: ");
        String email = prompt("Enter Official Email: ");

        RegisterOfficerRequest request = new RegisterOfficerRequest(name, badgeNumber, phoneNumber, email);
        RegisterOfficerResponse response = officerController.registerOfficer(request);

        System.out.println("\nResult: " + response.getMessage());
        if (response.getId() > 0) {
            System.out.println("Officer ID: " + response.getId());
            System.out.println("Name: " + response.getName());
            System.out.println("Badge Number: " + response.getBadgeNumber());
        }
    }

    private static void handleIssueTicket() {
        System.out.println("\n--- Issue Traffic Ticket ---");
        int driverId = promptInt("Enter Driver ID: ");
        int officerId = promptInt("Enter Officer ID: ");
        String plateNumber = prompt("Enter Vehicle Plate Number: ");

        System.out.println("\nAvailable Violation Types:");
        ViolationType[] violations = ViolationType.values();
        for (int count = 0; count < violations.length; count++) {
            System.out.printf("  %d. %-26s - Fine: NGN %,.2f (%s)%n",
                    (count + 1), violations[count].name(), violations[count].getDefaultFineAmount(), violations[count].getDescription());
        }

        int violationChoice = promptInt("Select Violation Number (1-" + violations.length + "): ");
        ViolationType selectedViolation = ViolationType.SPEEDING;
        if (violationChoice >= 1 && violationChoice <= violations.length) {
            selectedViolation = violations[violationChoice - 1];
        } else {
            System.out.println("Invalid selection. Defaulting to SPEEDING.");
        }

        System.out.println("Default fine for " + selectedViolation.name() + " is NGN " + selectedViolation.getDefaultFineAmount());
        String fineStr = prompt("Enter Fine Amount (press Enter to use default): ");
        double fineAmount = selectedViolation.getDefaultFineAmount();
        if (!fineStr.trim().isEmpty()) {
            try {
                double parsed = Double.parseDouble(fineStr.trim());
                if (parsed > 0) {
                    fineAmount = parsed;
                }
            } catch (NumberFormatException ignored) {
            }
        }

        String location = prompt("Enter Violation Location (e.g. Ikeja, Lagos): ");

        IssueTicketRequest request = new IssueTicketRequest(driverId, officerId, plateNumber, selectedViolation, fineAmount, location);
        IssueTicketResponse response = ticketController.issueTicket(request);

        System.out.println("\nResult: " + response.getMessage());
        if (response.getId() > 0) {
            printTicketDetails(response);
        }
    }

    private static void handlePayTicket() {
        System.out.println("\n--- Pay for Ticket ---");
        int ticketId = promptInt("Enter Ticket ID to pay: ");
        TicketResponse ticket = ticketController.viewTicket(ticketId);
        if (ticket == null) {
            System.out.println("Ticket with ID " + ticketId + " does not exist.");
            return;
        }

        System.out.printf("Ticket #%d | Plate: %s | Total Fine: NGN %,.2f | Amount Paid: NGN %,.2f | Status: %s%n",
                ticket.getId(), ticket.getPlateNumber(), ticket.getFineAmount(), ticket.getAmountPaid(),
                ticket.isPaid() ? "PAID" : "UNPAID");

        if (ticket.isPaid()) {
            System.out.println("This ticket is already fully paid.");
            return;
        }

        double remaining = ticket.getFineAmount() - ticket.getAmountPaid();
        System.out.printf("Outstanding Balance: NGN %,.2f%n", remaining);

        double amount = promptDouble("Enter Payment Amount: ");
        PayTicketRequest request = new PayTicketRequest(ticketId, amount);
        PayTicketResponse response = ticketController.payTicket(request);

        System.out.println("\nResult: " + response.getMessage());
        System.out.printf("Ticket ID: %d | Fine: NGN %,.2f | Total Paid: NGN %,.2f | Balance: NGN %,.2f | Fully Paid: %s%n",
                response.getTicketId(), response.getFineAmount(), response.getAmountPaid(), response.getBalance(),
                response.isPaid() ? "YES" : "NO");
    }

    private static void handleViewTicketById() {
        int ticketId = promptInt("Enter Ticket ID: ");
        TicketResponse ticket = ticketController.viewTicket(ticketId);
        if (ticket == null) {
            System.out.println("No ticket found with ID: " + ticketId);
        } else {
            printTicketDetails(ticket);
        }
    }

    private static void handleViewTicketsByPlate() {
        String plate = prompt("Enter Plate Number: ");
        ArrayList tickets = ticketController.viewTicketsByPlateNumber(plate);
        printTicketsList("Tickets for Plate " + plate, tickets);
    }

    private static void handleViewTicketsByDriverId() {
        int driverId = promptInt("Enter Driver ID: ");
        ArrayList tickets = ticketController.viewTicketsByDriverId(driverId);
        printTicketsList("Tickets for Driver #" + driverId, tickets);
    }

    private static void handleViewAllTickets() {
        ArrayList tickets = ticketController.viewAllTickets();
        printTicketsList("All Issued Tickets", tickets);
    }

    private static void handleViewUnpaidTickets() {
        ArrayList tickets = ticketController.viewUnpaidTickets();
        printTicketsList("Unpaid Traffic Tickets", tickets);
    }

    private static void handleViewPaidTickets() {
        ArrayList tickets = ticketController.viewPaidTickets();
        printTicketsList("Paid Traffic Tickets", tickets);
    }

    private static void handleViewAllDrivers() {
        ArrayList drivers = driverController.findAll();
        System.out.println("\n--- All Registered Drivers (" + drivers.size() + ") ---");
        if (drivers.isEmpty()) {
            System.out.println("No drivers registered yet.");
            return;
        }
        for (int count = 0; count < drivers.size(); count++) {
            Driver driver = (Driver) drivers.get(count);
            System.out.printf("ID: %-3d | Name: %-20s | License: %-15s | Phone: %-13s | Address: %s%n",
                    driver.getId(), driver.getName(), driver.getLicenseNumber(), driver.getPhoneNumber(), driver.getAddress());
        }
    }

    private static void handleViewAllVehicles() {
        ArrayList vehicles = vehicleController.findAll();
        System.out.println("\n--- All Registered Vehicles (" + vehicles.size() + ") ---");
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered yet.");
            return;
        }
        for (int count = 0; count < vehicles.size(); count++) {
            Vehicle vehicle = (Vehicle) vehicles.get(count);
            System.out.printf("ID: %-3d | Plate: %-12s | Make/Model: %-18s | Color: %-8s | Type: %-10s | Driver ID: %d%n",
                    vehicle.getId(), vehicle.getPlateNumber(), vehicle.getMake() + " " + vehicle.getModel(), vehicle.getColor(), vehicle.getVehicleType(), vehicle.getDriverId());
        }
    }

    private static void handleViewAllOfficers() {
        ArrayList officers = officerController.findAll();
        System.out.println("\n--- All Registered Officers (" + officers.size() + ") ---");
        if (officers.isEmpty()) {
            System.out.println("No officers registered yet.");
            return;
        }
        for (int count = 0; count < officers.size(); count++) {
            Officer officer = (Officer) officers.get(count);
            System.out.printf("ID: %-3d | Name: %-20s | Badge: %-10s | Phone: %-13s | Email: %s%n",
                    officer.getId(), officer.getName(), officer.getBadgeNumber(), officer.getPhoneNumber(), officer.getEmail());
        }
    }

    private static void handleSeedSampleData() {
        System.out.println("\nLoading sample demo data...");

        // Driver
        RegisterDriverRequest firstDriverRequest = new RegisterDriverRequest("Babajide Sanwo", "LAG-11223-CC", "08055554444", "babajide@example.com", "Marina, Lagos");
        RegisterDriverRequest secondDriverRequest = new RegisterDriverRequest("Chioma Okonkwo", "LAG-78392-BB", "08098765432", "chioma@example.com", "Surulere, Lagos");
        driverController.registerDriver(firstDriverRequest);
        driverController.registerDriver(secondDriverRequest);

        // Officer
        RegisterOfficerRequest firstOfficerRequest = new RegisterOfficerRequest("Inspector Gadget", "LST-9001", "08011223344", "gadget@lastma.gov.ng");
        RegisterOfficerRequest secondOfficerRequest = new RegisterOfficerRequest("Officer David", "LST-2001", "08055556666", "david@lastma.gov.ng");
        officerController.registerOfficer(firstOfficerRequest);
        officerController.registerOfficer(secondOfficerRequest);

        // Vehicle
        RegisterVehicleRequest firstVehicleRequest = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        RegisterVehicleRequest secondVehicleRequest = new RegisterVehicleRequest("APP-456BB", "Honda", "Civic", "Blue", VehicleType.CAR, 2);
        vehicleController.registerVehicle(firstVehicleRequest);
        vehicleController.registerVehicle(secondVehicleRequest);

        // Ticket
        IssueTicketRequest firstTicketRequest = new IssueTicketRequest(1, 1, "KJA-123AA", ViolationType.SPEEDING, 10000.0, "Ikeja Expressway");
        IssueTicketRequest secondTicketRequest = new IssueTicketRequest(2, 2, "APP-456BB", ViolationType.RUNNING_RED_LIGHT, 15000.0, "Yaba Junction");
        ticketController.issueTicket(firstTicketRequest);
        ticketController.issueTicket(secondTicketRequest);

        System.out.println("Sample data loaded successfully:");
        System.out.println("  - 2 Drivers registered (IDs 1, 2)");
        System.out.println("  - 2 Officers registered (IDs 1, 2)");
        System.out.println("  - 2 Vehicles registered (Plates: KJA-123AA, APP-456BB)");
        System.out.println("  - 2 Traffic Tickets issued (Ticket IDs 1, 2)");
    }

    private static void printTicketDetails(TicketResponse ticketResponse) {
        System.out.println("----------------------------------------");
        System.out.printf("Ticket ID      : #%d%n", ticketResponse.getId());
        System.out.printf("Driver ID      : %d%n", ticketResponse.getDriverId());
        System.out.printf("Officer ID     : %d%n", ticketResponse.getOfficerId());
        System.out.printf("Plate Number   : %s%n", ticketResponse.getPlateNumber());
        System.out.printf("Violation      : %s (%s)%n", ticketResponse.getViolationType().name(), ticketResponse.getViolationType().getDescription());
        System.out.printf("Fine Amount    : NGN %,.2f%n", ticketResponse.getFineAmount());
        System.out.printf("Amount Paid    : NGN %,.2f%n", ticketResponse.getAmountPaid());
        System.out.printf("Outstanding    : NGN %,.2f%n", Math.max(0.0, ticketResponse.getFineAmount() - ticketResponse.getAmountPaid()));
        System.out.printf("Status         : %s%n", ticketResponse.isPaid() ? "PAID" : "UNPAID");
        System.out.printf("Issued Date    : %s%n", ticketResponse.getIssueDate() != null ? ticketResponse.getIssueDate().toString() : "N/A");
        System.out.printf("Due Date       : %s%n", ticketResponse.getDueDate() != null ? ticketResponse.getDueDate().toString() : "N/A");
        System.out.printf("Location       : %s%n", ticketResponse.getLocation());
        System.out.println("----------------------------------------");
    }

    private static void printTicketDetails(IssueTicketResponse issueTicketResponse) {
        System.out.println("----------------------------------------");
        System.out.printf("Ticket ID      : #%d%n", issueTicketResponse.getId());
        System.out.printf("Driver ID      : %d%n", issueTicketResponse.getDriverId());
        System.out.printf("Officer ID     : %d%n", issueTicketResponse.getOfficerId());
        System.out.printf("Plate Number   : %s%n", issueTicketResponse.getPlateNumber());
        System.out.printf("Violation      : %s (%s)%n", issueTicketResponse.getViolationType().name(), issueTicketResponse.getViolationType().getDescription());
        System.out.printf("Fine Amount    : NGN %,.2f%n", issueTicketResponse.getFineAmount());
        System.out.printf("Amount Paid    : NGN %,.2f%n", issueTicketResponse.getAmountPaid());
        System.out.printf("Status         : %s%n", issueTicketResponse.isPaid() ? "PAID" : "UNPAID");
        System.out.printf("Issued Date    : %s%n", issueTicketResponse.getIssueDate() != null ? issueTicketResponse.getIssueDate().toString() : "N/A");
        System.out.printf("Due Date       : %s%n", issueTicketResponse.getDueDate() != null ? issueTicketResponse.getDueDate().toString() : "N/A");
        System.out.printf("Location       : %s%n", issueTicketResponse.getLocation());
        System.out.println("----------------------------------------");
    }

    private static void printTicketsList(String header, ArrayList tickets) {
        System.out.println("\n--- " + header + " (" + tickets.size() + ") ---");
        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
            return;
        }
        for (int count = 0; count < tickets.size(); count++) {
            TicketResponse ticketResponse = (TicketResponse) tickets.get(count);
            System.out.printf("ID: #%-3d | Plate: %-10s | Driver ID: %-3d | Violation: %-22s | Fine: NGN %,9.2f | Paid: NGN %,9.2f | Status: %s%n",
                    ticketResponse.getId(), ticketResponse.getPlateNumber(), ticketResponse.getDriverId(), ticketResponse.getViolationType().name(),
                    ticketResponse.getFineAmount(), ticketResponse.getAmountPaid(), ticketResponse.isPaid() ? "PAID" : "UNPAID");
        }
    }

    private static String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static int promptInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid integer number. Please try again.");
            }
        }
    }

    private static double promptDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid decimal number. Please try again.");
            }
        }
    }
}
