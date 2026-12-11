package business;
import data.EventRegistrationDAO;
import model.Event;
import model.Registration;
import model.RegistrationResult;
import java.util.List;


public class EventRegistrationService {

    private EventRegistrationDAO dao =
            new EventRegistrationDAO();

    public List<Event> showEvents() {
        return dao.getAllEvents();
    }

    public Event showEventDetails(int eventId) {

        if (eventId <= 0) {
            return null;
        }

        return dao.getEventById(eventId);
    }

    public RegistrationResult registerWithResult(int studentId,
                                                 int eventId) {

        if (studentId <= 0) {
            return RegistrationResult.INVALID_STUDENT_ID;
        }

        if (eventId <= 0) {
            return RegistrationResult.INVALID_EVENT_ID;
        }

        // Check that the event exists
        Event event = dao.getEventById(eventId);

        if (event == null) {
            return RegistrationResult.EVENT_NOT_FOUND;
        }

        // Check for duplicate registration
        if (dao.isAlreadyRegistered(studentId, eventId)) {
            return RegistrationResult.ALREADY_REGISTERED;
        }
// Testing GitHub Actions workflow
        Registration registration =
                new Registration(studentId, eventId);

        if (dao.registerStudent(registration)) {
            return RegistrationResult.SUCCESS;
        }

        return RegistrationResult.REGISTRATION_FAILED;
    }
    public boolean registerForEvent(int studentId, int eventId) {
        return registerWithResult(studentId, eventId)
                == RegistrationResult.SUCCESS;
    }
}
