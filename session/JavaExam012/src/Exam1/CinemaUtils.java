package Exam1;

import Exam1.Cinema;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class CinemaUtils {
    public final Map<Integer, Cinema> shows;

    public CinemaUtils() {
        shows = new HashMap<>();
    }

    // --- 1. Add New Movie ---
    public boolean addMovie(Cinema movie) {
        if (shows.containsKey(movie.getId())) {
            System.out.println("Error: A movie with ID " + movie.getId() + " already exists.");
            return false;
        }
        shows.put(movie.getId(), movie);
        return true;
    }

    // --- 5. Display all shows ---
    public void displayShows() {
        if (shows.isEmpty()) {
            System.out.println("\n--- No movie added ---");
            return;
        }
        System.out.println("\n--- Total shows (" + shows.size() + " Movies) ---");
        // Sort by ID for consistent display
        shows.values().stream()
                .sorted(Comparator.comparing(Cinema::getId))
                .forEach(System.out::println);
        System.out.println("----------------------------------------");
    }

    public boolean movieExists(int id) {
        return shows.containsKey(id);
    }

    public boolean getMovieAvailability(int id) {
        return shows.get(id).isAvailable();
    }

    // --- 2. Update Availability of a Movie ---
    public boolean updateAvailability(int id, boolean newAvailability) {
        Cinema movie = shows.get(id);
        if (movie == null) {
            System.out.println("Error: Movie with ID " + id + " not found.");
            return false;
        }
        movie.setAvailabilityStatus(newAvailability);
        System.out.println("Availability updated for ID " + id + ". New availability: " + newAvailability);
        return true;
    }
}