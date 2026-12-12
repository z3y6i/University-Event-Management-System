
package business;

import data.RegistrationRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CancelRegistrationServiceTest {

    // Test student ID validation
    @Test
    void testValidStudentId() {
        RegistrationRepository repo = new RegistrationRepository();
        CancelRegistrationService service = new CancelRegistrationService(repo);

        assertTrue(service.isValidStudentId("202308643"));
        assertFalse(service.isValidStudentId("ABC"));
        assertFalse(service.isValidStudentId(""));
        assertFalse(service.isValidStudentId(null));
        assertFalse(service.isValidStudentId("0"));
        assertFalse(service.isValidStudentId("-1"));
        assertFalse(service.isValidStudentId("000"));
    }

    // Test event ID validation
    @Test
    void testValidEventId() {
        RegistrationRepository repo = new RegistrationRepository();
        CancelRegistrationService service = new CancelRegistrationService(repo);

        assertTrue(service.isValidEventId("1"));
        assertTrue(service.isValidEventId("123"));
        assertFalse(service.isValidEventId("EV001"));
        assertFalse(service.isValidEventId(""));
        assertFalse(service.isValidEventId(null));
        assertFalse(service.isValidEventId("0"));
        assertFalse(service.isValidEventId("-1"));
        assertFalse(service.isValidEventId("ABC"));
    }

    // Test successful cancellation
    @Test
    void testSuccessfulCancellation() {
        RegistrationRepository repo = new RegistrationRepository();
        repo.addRegistration("202308643", "1");

        CancelRegistrationService service = new CancelRegistrationService(repo);

        String result = service.cancelRegistration("202308643", "1");

        assertEquals("Registration cancelled successfully!", result);
        assertFalse(repo.isRegistered("202308643", "1"));
    }

    // Test registration not found
    @Test
    void testRegistrationNotFound() {
        RegistrationRepository repo = new RegistrationRepository();
        CancelRegistrationService service = new CancelRegistrationService(repo);

        String result = service.cancelRegistration("202308643", "999");

        assertEquals("Registration not found!", result);
    }

    // Test invalid student ID
    @Test
    void testInvalidStudentCancellation() {
        RegistrationRepository repo = new RegistrationRepository();
        CancelRegistrationService service = new CancelRegistrationService(repo);

        String result = service.cancelRegistration("ABC", "1");

        assertEquals("Invalid Student ID!", result);
    }

    // Test invalid event ID
    @Test
    void testInvalidEventCancellation() {
        RegistrationRepository repo = new RegistrationRepository();
        CancelRegistrationService service = new CancelRegistrationService(repo);

        String result = service.cancelRegistration("202308643", "ABC");

        assertEquals("Invalid Event ID!", result);
    }

    // Test registration count after cancellation
    @Test
    void testCountAfterCancellation() {
        RegistrationRepository repo = new RegistrationRepository();
        repo.addRegistration("202308643", "1");
        repo.addRegistration("202300111", "1");

        CancelRegistrationService service = new CancelRegistrationService(repo);
        service.cancelRegistration("202308643", "1");

        assertEquals(1, service.getEventRegistrationCount("1"));
    }
}
