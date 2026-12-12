package business;

import model.Event;
import org.junit.jupiter.api.Test;
import model.RegistrationResult;
import static org.junit.jupiter.api.Assertions.*;

public class EventRegistrationServiceTest {

    EventRegistrationService service =
            new EventRegistrationService();

    @Test
    void testShowEventDetails() {

        Event event = service.showEventDetails(1);

        assertNotNull(event);
        assertEquals("AI Workshop", event.getName());
    }

    @Test
    void testInvalidEventId() {

        Event event = service.showEventDetails(-1);

        assertNull(event);
    }

    @Test
    void testRegisterForEvent() {

        boolean result =
                service.registerForEvent(100, 1);

        assertTrue(result);
    }
    @Test
    void testSuccessfulRegistrationResult() {
        assertEquals(RegistrationResult.SUCCESS,
                service.registerWithResult(101, 1));
    }

    @Test
    void testInvalidStudentIdResult() {
        assertEquals(RegistrationResult.INVALID_STUDENT_ID,
                service.registerWithResult(-1, 1));
    }

    @Test
    void testInvalidEventIdResult() {
        assertEquals(RegistrationResult.INVALID_EVENT_ID,
                service.registerWithResult(102, -1));
    }

    @Test
    void testEventNotFoundResult() {
        assertEquals(RegistrationResult.EVENT_NOT_FOUND,
                service.registerWithResult(103, 999));
    }

    @Test
    void testDuplicateRegistrationResult() {
        assertEquals(RegistrationResult.SUCCESS,
                service.registerWithResult(104, 1));

        assertEquals(RegistrationResult.ALREADY_REGISTERED,
                service.registerWithResult(104, 1));
    }
}