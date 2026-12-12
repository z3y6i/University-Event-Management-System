
package business;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class CreateEventServiceTest {

    @Test
    public void createEventSuccessfully() {

        CreateEventService service = new CreateEventService();

        boolean result = service.createEvent(
                "Workshop",
                "Java Basics",
                "Lab 1",
                LocalDate.now().plusDays(7),
                30
        );

        assertTrue(result);
    }

    @Test
    public void createEventWithInvalidCapacity() {

        CreateEventService service = new CreateEventService();

        boolean result = service.createEvent(
                "Workshop",
                "Java Basics",
                "Lab 1",
                LocalDate.now().plusDays(7),
                0
        );

        assertFalse(result);
    }

    @Test
    public void createEventWithPastDate() {

        CreateEventService service = new CreateEventService();

        boolean result = service.createEvent(
                "Workshop",
                "Java Basics",
                "Lab 1",
                LocalDate.now().minusDays(1),
                30
        );

        assertFalse(result);
    }

    @Test
    public void createEventWithNullDate() {

        CreateEventService service = new CreateEventService();

        boolean result = service.createEvent(
                "Workshop",
                "Java Basics",
                "Lab 1",
                null,
                30
        );

        assertFalse(result);
    }
}
