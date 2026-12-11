package business;

import data.Event;
import data.SearchEventRepo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;

/**
 * Business layer class that contains the logic for searching events.
 *
 * <p>Students can search events by keyword, category, location, date, date range,
 * or combine multiple filters. This class gets the events from the data layer
 * and returns only the ones that match.</p>
 */
public class SearchEventService {

    private final SearchEventRepo repo;

    /**
     * Creates the service using the given repository as the source of events.
     *
     * @param repo the repository that stores the events
     * @throws IllegalArgumentException if the repository is null
     */
    public SearchEventService(SearchEventRepo repo) {
        if (repo == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }
        this.repo = repo;
    }

    /**
     * Returns all non-null events stored in the repository.
     *
     * @return list of all available events
     */
    public List<Event> getAllEvents() {
        return filterEvents(event -> true);
    }

    /**
     * Finds events whose name or description contains the keyword.
     * The search ignores upper and lower case.
     *
     * @param keyword the word to search for, e.g. "workshop"
     * @return the matching events, or an empty list if none match
     * @throws IllegalArgumentException if the keyword is null or blank
     */
    public List<Event> searchByKeyword(String keyword) {
        String normalized = requireNonBlank(keyword, "Keyword cannot be empty")
                .toLowerCase(Locale.ROOT);
        return filterEvents(event -> matchesKeyword(event, normalized));
    }

    /**
     * Finds events that belong to the given category.
     * The category must match exactly, ignoring upper and lower case.
     *
     * @param category the category to search for, e.g. "Sports"
     * @return the matching events, or an empty list if none match
     * @throws IllegalArgumentException if the category is null or blank
     */
    public List<Event> searchByCategory(String category) {
        String normalized = requireNonBlank(category, "Category cannot be empty");
        return filterEvents(event -> matchesCategory(event, normalized));
    }

    /**
     * Finds events whose location contains the given text, ignoring upper and lower case.
     *
     * @param location the location text to search for, e.g. "Lab" or "Main Hall"
     * @return the matching events, or an empty list if none match
     * @throws IllegalArgumentException if the location is null or blank
     */
    public List<Event> searchByLocation(String location) {
        String normalized = requireNonBlank(location, "Location cannot be empty")
                .toLowerCase(Locale.ROOT);
        return filterEvents(event -> containsIgnoreCase(event.getLocation(), normalized));
    }

    /**
     * Finds events that take place on the given date.
     *
     * @param date the date to search for
     * @return the matching events, or an empty list if none match
     * @throws IllegalArgumentException if the date is null
     */
    public List<Event> searchByDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        return filterEvents(event -> date.equals(event.getDate()));
    }

    /**
     * Finds events taking place within the given date range (inclusive), sorted by date.
     *
     * @param startDate the start of the date range (inclusive)
     * @param endDate   the end of the date range (inclusive)
     * @return matching events sorted chronologically, or an empty list if none match
     * @throws IllegalArgumentException if either date is null or startDate is after endDate
     */
    public List<Event> searchByDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }
        List<Event> results = filterEvents(event -> {
            LocalDate eventDate = event.getDate();
            return eventDate != null && !eventDate.isBefore(startDate) && !eventDate.isAfter(endDate);
        });
        results.sort(Comparator.comparing(Event::getDate));
        return results;
    }

    /**
     * Finds events taking place on or after the given date, sorted chronologically.
     *
     * @param fromDate the earliest date to include
     * @return upcoming events sorted by date, or an empty list if none match
     * @throws IllegalArgumentException if fromDate is null
     */
    public List<Event> searchUpcomingEvents(LocalDate fromDate) {
        if (fromDate == null) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        List<Event> results = filterEvents(event ->
                event.getDate() != null && !event.getDate().isBefore(fromDate));
        results.sort(Comparator.comparing(Event::getDate));
        return results;
    }

    /**
     * Searches events using any combination of optional filters.
     * Null or blank parameters are ignored. If all filters are omitted, all events are returned.
     *
     * @param keyword  optional keyword to match in name or description
     * @param category optional exact category name (case-insensitive)
     * @param date     optional exact event date
     * @return events matching all provided filters
     */
    public List<Event> searchEvents(String keyword, String category, LocalDate date) {
        return searchEvents(keyword, category, null, date);
    }

    /**
     * Searches events using any combination of optional filters, including location.
     * Null or blank parameters are ignored. If all filters are omitted, all events are returned.
     *
     * @param keyword  optional keyword to match in name or description
     * @param category optional exact category name (case-insensitive)
     * @param location optional partial location text (case-insensitive)
     * @param date     optional exact event date
     * @return events matching all provided filters
     */
    public List<Event> searchEvents(String keyword, String category, String location, LocalDate date) {
        String normalizedKeyword = isBlank(keyword) ? null : keyword.trim().toLowerCase(Locale.ROOT);
        String normalizedCategory = isBlank(category) ? null : category.trim();
        String normalizedLocation = isBlank(location) ? null : location.trim().toLowerCase(Locale.ROOT);

        return filterEvents(event ->
                (normalizedKeyword == null || matchesKeyword(event, normalizedKeyword))
                        && (normalizedCategory == null || matchesCategory(event, normalizedCategory))
                        && (normalizedLocation == null || containsIgnoreCase(event.getLocation(), normalizedLocation))
                        && (date == null || date.equals(event.getDate())));
    }

    /**
     * Returns all distinct, non-blank event categories sorted alphabetically.
     * Categories differing only in capitalization (e.g. "Technology" and "technology")
     * are treated as the same category.
     *
     * @return sorted list of available categories
     */
    public List<String> getAvailableCategories() {
        List<Event> events = repo.getAllEvents();
        if (events == null) {
            return new ArrayList<>();
        }
        Set<String> categories = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Event event : events) {
            if (event != null && !isBlank(event.getCategory())) {
                categories.add(event.getCategory().trim());
            }
        }
        return new ArrayList<>(categories);
    }

    private List<Event> filterEvents(Predicate<Event> criteria) {
        List<Event> events = repo.getAllEvents();
        List<Event> results = new ArrayList<>();
        if (events == null) {
            return results;
        }
        for (Event event : events) {
            if (event != null && criteria.test(event)) {
                results.add(event);
            }
        }
        return results;
    }

    private static boolean matchesKeyword(Event event, String normalizedKeyword) {
        return containsIgnoreCase(event.getName(), normalizedKeyword)
                || containsIgnoreCase(event.getDescription(), normalizedKeyword);
    }

    private static boolean matchesCategory(Event event, String normalizedCategory) {
        String category = event.getCategory();
        return category != null && category.trim().equalsIgnoreCase(normalizedCategory);
    }

    private static boolean containsIgnoreCase(String field, String normalizedQuery) {
        return field != null && field.toLowerCase(Locale.ROOT).contains(normalizedQuery);
    }

    private static String requireNonBlank(String value, String errorMessage) {
        if (isBlank(value)) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value.trim();
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
