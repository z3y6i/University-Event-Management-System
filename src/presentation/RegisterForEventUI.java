
package presentation;
import business.EventRegistrationService;
import model.Event;
import model.RegistrationResult;
import java.util.Scanner;
public class RegisterForEventUI {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        EventRegistrationService service =
                new EventRegistrationService();

        int choice;

        do {
            System.out.println("\n===== Event Management System =====");
            System.out.println("1. Show All Events");
            System.out.println("2. Show Event Details");
            System.out.println("3. Register for Event");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                if (!input.hasNext()) {
                    break;
                }

                System.out.println("Invalid input. Please enter a number.");
                input.next();
                choice = 0;
                continue;
            }
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n===== Available Events =====");

                    for (Event event : service.showEvents()) {
                        System.out.println(
                                event.getEventId() + ". "
                                        + event.getName());
                    }
                    break;

                case 2:
                    System.out.print("Enter Event ID: ");
                    int detailsId = input.nextInt();

                    Event event =
                            service.showEventDetails(detailsId);

                    if (event != null) {
                        System.out.println("\n===== Event Details =====");
                        event.showDetails();
                    } else {
                        System.out.println("Event not found.");
                    }
                    break;


                case 3:
                    System.out.print("Enter Student ID: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Invalid Student ID.");

                        if (input.hasNext()) {
                            input.next();
                        }

                        break;
                    }
                    int studentId = input.nextInt();

                    System.out.print("Enter Event ID: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Invalid Event ID.");

                        if (input.hasNext()) {
                            input.next();
                        }

                        break;
                    }
                    int eventId = input.nextInt();

                    RegistrationResult result =
                            service.registerWithResult(studentId, eventId);

                    switch (result) {

                        case SUCCESS:
                            System.out.println("Registration Successful!");
                            break;

                        case INVALID_STUDENT_ID:
                            System.out.println("Student ID must be positive.");
                            break;

                        case INVALID_EVENT_ID:
                            System.out.println("Event ID must be positive.");
                            break;

                        case EVENT_NOT_FOUND:
                            System.out.println("Event not found.");
                            break;

                        case ALREADY_REGISTERED:
                            System.out.println(
                                    "You are already registered for this event.");
                            break;

                        case REGISTRATION_FAILED:
                            System.out.println("Registration failed.");
                            break;
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        input.close();
    }
}
