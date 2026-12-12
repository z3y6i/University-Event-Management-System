
package presentation;

import business.CreateEventService;
import business.SearchEventService;
import business.EventRegistrationService;
import business.CancelRegistrationService;
import data.SearchEventRepo;
import data.RegistrationRepository;
import model.Event;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Main entry point for the University Event Management System.
 * Provides access to all system use cases.
 */
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Initialize services and repositories
        CreateEventService createService =
                new CreateEventService();

        SearchEventRepo searchRepo =
                new SearchEventRepo();

        SearchEventService searchService =
                new SearchEventService(searchRepo);

        EventRegistrationService registerService =
                new EventRegistrationService();

        RegistrationRepository registrationRepo =
                new RegistrationRepository();

        CancelRegistrationService cancelService =
                new CancelRegistrationService(registrationRepo);

        SearchEventUI searchUI =
                new SearchEventUI(searchService, input);

        // Sample registrations
        registrationRepo.addRegistration("202308643", "EV001");
        registrationRepo.addRegistration("202300111", "EV001");

        String choice;

        do {
            System.out.println("\n===== University Event Management System =====");
            System.out.println("1. Create Event");
            System.out.println("2. Search Events");
            System.out.println("3. Show All Events");
            System.out.println("4. Show Event Details");
            System.out.println("5. Register for Event");
            System.out.println("6. Cancel Registration");
            System.out.println("7. View Registrations");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextLine().trim();

            try {
                switch (choice) {

                    case "1":
                        createEvent(input, createService);
                        break;

                    case "2":
                        searchUI.start();
                        break;

                    case "3":
                        showAllEvents(registerService);
                        break;

                    case "4":
                        showEventDetails(input, registerService);
                        break;

                    case "5":
                        registerForEvent(input, registerService);
                        break;

                    case "6":
                        cancelRegistration(input, cancelService);
                        break;

                    case "7":
                        registrationRepo.displayRegistrations();
                        break;

                    case "0":
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (!choice.equals("0"));

        input.close();
    }

    /**
     * Collects event information and creates a new event.
     */
    private static void createEvent(
            Scanner input, CreateEventService service) {

        System.out.println("\n===== Create Event =====");

        System.out.print("Enter Event Title: ");
        String title = input.nextLine();

        System.out.print("Enter Event Description: ");
        String description = input.nextLine();

        System.out.print("Enter Event Location: ");
        String location = input.nextLine();

        System.out.print("Enter Event Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(input.nextLine());

        System.out.print("Enter Event Capacity: ");
        int capacity = Integer.parseInt(input.nextLine());

        boolean success = service.createEvent(
                title, description, location, date, capacity);

        if (success) {
            System.out.println("Event created successfully.");
        } else {
            System.out.println("Invalid event information.");
        }
    }

    /**
     * Displays all available events.
     */
    private static void showAllEvents(
            EventRegistrationService service) {

        System.out.println("\n===== Available Events =====");

        for (Event event : service.showEvents()) {
            System.out.println(
                    event.getEventId() + ". " + event.getName());
        }
    }

    /**
     * Displays details of a selected event.
     */
    private static void showEventDetails(
            Scanner input, EventRegistrationService service) {

        System.out.print("Enter Event ID: ");
        int eventId = Integer.parseInt(input.nextLine());

        Event event = service.showEventDetails(eventId);

        if (event != null) {
            event.showDetails();
        } else {
            System.out.println("Event not found.");
        }
    }

    /**
     * Registers a student for a selected event.
     */
    private static void registerForEvent(
            Scanner input, EventRegistrationService service) {

        System.out.println("\n===== Register for Event =====");

        System.out.print("Enter Student ID: ");
        int studentId = Integer.parseInt(input.nextLine());

        System.out.print("Enter Event ID: ");
        int eventId = Integer.parseInt(input.nextLine());

        boolean success =
                service.registerForEvent(studentId, eventId);

        if (success) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    /**
     * Cancels an existing student registration.
     */
    private static void cancelRegistration(
            Scanner input, CancelRegistrationService service) {

        System.out.println("\n===== Cancel Registration =====");

        System.out.print("Enter Student ID: ");
        String studentId = input.nextLine().trim();

        System.out.print("Enter Event ID (e.g. EV001): ");
        String eventId = input.nextLine().trim();

        if (!service.isValidStudentId(studentId)
                || !service.isValidEventId(eventId)) {

            System.out.println("Invalid ID!");
            return;
        }

        if (!service.checkRegistration(studentId, eventId)) {
            System.out.println("Registration not found!");
            return;
        }

        System.out.print("Confirm cancellation (yes/no): ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println(
                    service.cancelRegistration(studentId, eventId));
        } else {
            System.out.println("Cancellation cancelled.");
        }
    }
}
