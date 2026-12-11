package business;

import data.Event;
import data.SearchEventRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link SearchEventService} business layer class.
 * The tests use the sample events that {@link SearchEventRepo} is created with.
 */
class SearchEventServiceTest {

    private SearchEventService service;

    @BeforeEach
    void setUp() {
        service = new SearchEventService(new SearchEventRepo());
    }

    /** Returns the ids of the given events, to make assertions short. */
    private List<Integer> ids(List<Event> events) {
        return events.stream().map(Event::getId).toList();
    }

    // ----- constructor -----

    @Test
    void constructorWithNullRepoThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new SearchEventService(null));
        assertEquals("Repository cannot be null", e.getMessage());
    }

    // ----- searchByKeyword -----

    @Test
    void searchByKeywordMatchesName() {
        assertEquals(List.of(1), ids(service.searchByKeyword("Workshop")));
    }

    @Test
    void searchByKeywordMatchesDescription() {
        // "internship" only appears in the Career Fair description
        assertEquals(List.of(3), ids(service.searchByKeyword("internship")));
    }

    @Test
    void searchByKeywordIgnoresCase() {
        assertEquals(List.of(1), ids(service.searchByKeyword("aI wOrKsHoP")));
    }

    @Test
    void searchByKeywordIgnoresSurroundingSpaces() {
        assertEquals(List.of(1), ids(service.searchByKeyword("   workshop   ")));
    }

    @Test
    void searchByKeywordReturnsAllMatches() {
        // "ball" is in "Football Tournament" and "Basketball Training"
        assertEquals(List.of(2, 6), ids(service.searchByKeyword("ball")));
    }

    @Test
    void searchByKeywordWithNoMatchReturnsEmptyList() {
        assertTrue(service.searchByKeyword("chess").isEmpty());
    }

    @Test
    void searchByNullKeywordThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchByKeyword(null));
        assertEquals("Keyword cannot be empty", e.getMessage());
    }

    @Test
    void searchByEmptyKeywordThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.searchByKeyword(""));
    }

    @Test
    void searchByBlankKeywordThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.searchByKeyword("   "));
    }

    // ----- searchByCategory -----

    @Test
    void searchByCategoryReturnsAllEventsInCategory() {
        assertEquals(List.of(1, 4), ids(service.searchByCategory("Technology")));
    }

    @Test
    void searchByCategoryIgnoresCase() {
        assertEquals(List.of(2, 6), ids(service.searchByCategory("sPoRtS")));
    }

    @Test
    void searchByCategoryIgnoresSurroundingSpaces() {
        assertEquals(List.of(5), ids(service.searchByCategory("  Culture  ")));
    }

    @Test
    void searchByCategoryRequiresExactMatch() {
        // part of a category name should not match
        assertTrue(service.searchByCategory("Tech").isEmpty());
    }

    @Test
    void searchByUnknownCategoryReturnsEmptyList() {
        assertTrue(service.searchByCategory("Music").isEmpty());
    }

    @Test
    void searchByNullCategoryThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchByCategory(null));
        assertEquals("Category cannot be empty", e.getMessage());
    }

    @Test
    void searchByBlankCategoryThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.searchByCategory("   "));
    }

    // ----- searchByDate -----

    @Test
    void searchByDateReturnsSingleEvent() {
        assertEquals(List.of(1), ids(service.searchByDate(LocalDate.of(2026, 11, 5))));
    }

    @Test
    void searchByDateReturnsAllEventsOnThatDay() {
        assertEquals(List.of(3, 4), ids(service.searchByDate(LocalDate.of(2026, 11, 20))));
    }

    @Test
    void searchByDateWithNoEventsReturnsEmptyList() {
        assertTrue(service.searchByDate(LocalDate.of(2026, 1, 1)).isEmpty());
    }

    @Test
    void searchByNullDateThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchByDate(null));
        assertEquals("Date cannot be empty", e.getMessage());
    }

    // ----- events added later -----

    @Test
    void searchFindsEventAddedToRepo() {
        SearchEventRepo repo = new SearchEventRepo();
        repo.addEvent(new Event(7, "Robotics Club", "Technology", LocalDate.of(2026, 11, 15),
                "Lab 1", "Build robots.", 25));
        SearchEventService serviceWithNewEvent = new SearchEventService(repo);

        assertEquals(List.of(7), ids(serviceWithNewEvent.searchByKeyword("robot")));
        assertEquals(List.of(1, 4, 7), ids(serviceWithNewEvent.searchByCategory("Technology")));
        assertEquals(List.of(7), ids(serviceWithNewEvent.searchByDate(LocalDate.of(2026, 11, 15))));
    }

    // ----- getAllEvents & null safety -----

    @Test
    void getAllEventsReturnsAllStoredEvents() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6), ids(service.getAllEvents()));
    }

    @Test
    void searchSafelyIgnoresEventsWithNullFields() {
        SearchEventRepo repo = new SearchEventRepo();
        repo.addEvent(new Event(99, null, null, null, null, null, 10));
        SearchEventService nullSafeService = new SearchEventService(repo);

        assertEquals(List.of(1), ids(nullSafeService.searchByKeyword("workshop")));
        assertEquals(List.of(1, 4), ids(nullSafeService.searchByCategory("Technology")));
        assertEquals(List.of(1), ids(nullSafeService.searchByLocation("Room 2051")));
        assertEquals(List.of(1), ids(nullSafeService.searchByDate(LocalDate.of(2026, 11, 5))));
    }

    // ----- searchByLocation -----

    @Test
    void searchByLocationMatchesPartialIgnoringCaseAndSpaces() {
        assertEquals(List.of(1, 4), ids(service.searchByLocation("  building s40  ")));
    }

    @Test
    void searchByBlankLocationThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchByLocation("   "));
        assertEquals("Location cannot be empty", e.getMessage());
    }

    // ----- searchByDateRange -----

    @Test
    void searchByDateRangeIncludesBoundariesAndSortsChronologically() {
        SearchEventRepo repo = new SearchEventRepo();
        repo.addEvent(new Event(7, "Earlier Tech", "Technology", LocalDate.of(2026, 11, 10),
                "Lab 2", "Tech session", 30));
        SearchEventService customService = new SearchEventService(repo);

        assertEquals(List.of(1, 7, 2),
                ids(customService.searchByDateRange(LocalDate.of(2026, 11, 5), LocalDate.of(2026, 11, 12))));
    }

    @Test
    void searchByDateRangeWithInvalidBoundsThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.searchByDateRange(null, LocalDate.of(2026, 11, 12)));
        assertThrows(IllegalArgumentException.class,
                () -> service.searchByDateRange(LocalDate.of(2026, 11, 12), null));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchByDateRange(LocalDate.of(2026, 11, 20), LocalDate.of(2026, 11, 10)));
        assertEquals("Start date cannot be after end date", e.getMessage());
    }

    // ----- searchUpcomingEvents -----

    @Test
    void searchUpcomingEventsReturnsEventsOnOrAfterDateSorted() {
        assertEquals(List.of(5, 6), ids(service.searchUpcomingEvents(LocalDate.of(2026, 12, 3))));
    }

    @Test
    void searchUpcomingEventsWithNullDateThrowsException() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> service.searchUpcomingEvents(null));
        assertEquals("Date cannot be empty", e.getMessage());
    }

    // ----- combined searchEvents -----

    @Test
    void searchEventsCombinesProvidedFiltersAndIgnoresOmittedOnes() {
        assertEquals(List.of(4),
                ids(service.searchEvents("cyber", "technology", LocalDate.of(2026, 11, 20))));
        assertEquals(List.of(3, 4),
                ids(service.searchEvents("  ", null, LocalDate.of(2026, 11, 20))));
        assertEquals(List.of(1, 2, 3, 4, 5, 6),
                ids(service.searchEvents(null, "", null)));
        assertEquals(List.of(4),
                ids(service.searchEvents(null, "Technology", "Auditorium", LocalDate.of(2026, 11, 20))));
        assertEquals(List.of(1, 4),
                ids(service.searchEvents(null, "  ", "Building S40", null)));
    }

    // ----- getAvailableCategories -----

    @Test
    void getAvailableCategoriesReturnsDistinctSortedCategories() {
        assertEquals(List.of("Career", "Culture", "Sports", "Technology"),
                service.getAvailableCategories());
    }

    @Test
    void getAvailableCategoriesDeduplicatesCaseInsensitivelyAndIgnoresNullOrBlank() {
        SearchEventRepo repo = new SearchEventRepo();
        repo.addEvent(new Event(7, "ML Meetup", "  technology  ", LocalDate.of(2026, 11, 25),
                "Lab 3", "Machine learning talk", 40));
        repo.addEvent(new Event(8, "Null Category Event", null, LocalDate.of(2026, 11, 26),
                "Lab 4", "No category", 20));
        repo.addEvent(new Event(9, "Blank Category Event", "   ", LocalDate.of(2026, 11, 27),
                "Lab 5", "Blank category", 20));
        repo.addEvent(new Event(10, "Duplicate Sports", "SPORTS", LocalDate.of(2026, 11, 28),
                "Gym", "Sports event", 50));

        SearchEventService customService = new SearchEventService(repo);
        assertEquals(List.of("Career", "Culture", "Sports", "Technology"),
                customService.getAvailableCategories());
    }
}
