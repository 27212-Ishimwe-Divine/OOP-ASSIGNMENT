package qn2;

import java.time.LocalDateTime;
import java.util.Scanner;

public class FlightBookingApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String studentID = "[27212]";

        System.out.println("=== Flight Booking System ===");

        // --- Passenger Information ---
        System.out.print("Passenger Name: ");
        String passengerName = sc.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Gender (Male/Female/Other): ");
        String gender = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        System.out.print("Seat Number: ");
        String seatNumber = sc.nextLine();

        System.out.print("Travel Class (Economy/Business/First): ");
        String travelClass = sc.nextLine();

        // --- Flight and Airline Information
        String airportName = "Kigali International";
        String airportCode = "KGL";
        String location = "Kigali";

        String airlineName = "RwandaAir";
        String airlineCode = "RWA";
        String contactEmail = "info@rwa.com";

        String flightNumber = "WB202";
        String departure = "Kigali";
        String destination = "Nairobi";
        double baseFare = 200.0;

        // --- Pilot Information ---
        String pilotName = "Capt. Niyomugabo";
        String licenseNumber = "LN5543";
        int experienceYears = 10;

        // --- Cabin Crew Information ---
        String crewName = "Alice";
        String role = "Cabin";
        String shift = "Day";

        // --- Booking & Payment Information ---
        LocalDateTime bookingDate = LocalDateTime.now();
        LocalDateTime paymentDate = LocalDateTime.now();
        String paymentMethod = "Credit Card";
        double amountPaid = baseFare;

        // --- Ticket Information ---
        String ticketNumber = "TK12345";
        LocalDateTime issueDate = LocalDateTime.now();

        // --- Create Ticket object ---
        Ticket ticket = new Ticket(
                1, LocalDateTime.now(), LocalDateTime.now(),
                airportName, airportCode, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination,
                baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate);

        // --- Print ticket details with student ID ---
        System.out.println("\n" + ticket.generateTicketDetails() + "\n" + studentID);

        sc.close();
    }

}
