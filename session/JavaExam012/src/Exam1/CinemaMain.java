package Exam1;

import movieExceptions.MovieNotAvailableException;
import movieExceptions.MovieNotFoundException;
import Exam1.Genre;
import Exam1.Cinema;
import Exam1.CinemaUtils;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class CinemaMain {
    private final CinemaUtils manager = new CinemaUtils();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Create a new instance and run the application
        new CinemaMain().run();
    }

    public void run() {

        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                switch (choice) {
                    case 1: addMovieMenu(); break;
                    case 2: try{
                        updateMovieAvailabilityMenu();
                    } catch (MovieNotFoundException e){System.out.println(e.getMessage());}
                        break;
                    case 3: setMovieDiscountMenu(); break;
                    case 4: removeOldMoviesMenu(); break;
                    case 5: manager.displayShows(); break;
                    case 6: running = false; System.out.println("Exiting application. Goodbye!"); break;

                    case 100: try{
                        watchMovieMenu();
                    } catch (MovieNotAvailableException e) {
                        System.out.println(e.getMessage());
                    }break; // Extra menu option for testing of adding discount
                    case 101: watchChangeAddedDateMenu(); break;
                    default: System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                }
            }catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number for the menu option.");
                scanner.nextLine(); // Consume the invalid input
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
    private void displayMenu() {
        System.out.println("\n--- CineStream Management System ---");
        System.out.println("1. Add New Movie");
        System.out.println("2. Update availability of a Movie");
        System.out.println("3. Set Discount for movies that have not been watched in the last 3 months");
        System.out.println("4. Remove Movies That Have Not Been watched and added over 2 years ago");
        System.out.println("5. Display all shows");
        System.out.println("6. Exit");

        System.out.println("100. Watch a movie"); // Extra menu option for testing
        System.out.println("101. Update movie added date "); // Extra menu option for testing of removal of old movies
        System.out.print("Enter your choice: ");
    }

    // Add New Movie
    private void addMovieMenu() {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        Genre genre = promptGenre();
        if (genre == null) return;

        int releaseYear;
        try {
            System.out.print("Enter Release Year: ");
            releaseYear = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Validation Error: Invalid release year input.");
            scanner.nextLine();
            return;
        }

        double price;
        try {
            System.out.print("Enter Price (INR): ");
            price = scanner.nextDouble();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Validation Error: Invalid price input.");
            scanner.nextLine();
            return;
        }

        boolean availabilityStatus;
        try {
            System.out.print("Is the movie available for streaming? (true/false): ");
            availabilityStatus = scanner.nextBoolean();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Validation Error: Invalid availability status input.");
            scanner.nextLine();
            return;
        }

        try {
            Cinema newMovie = new Cinema(title, genre, releaseYear, price, availabilityStatus);
            if (manager.addMovie(newMovie)) {
                System.out.println("Book added successfully!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating book: " + e.getMessage());
        }
    }

    // Update Availability of a Movie
    private void updateMovieAvailabilityMenu() {
        System.out.print("Enter Movie ID to update availability: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (!manager.movieExists(id)) {
            throw new MovieNotFoundException("Movie with ID " + id + " not found!");
        }
        boolean currentAvailability = manager.getMovieAvailability(id);
        System.out.println("Current availability: " + currentAvailability);
        System.out.print("Enter new availability status (true/false): ");
        try {
            boolean newAvailability = scanner.nextBoolean();
            scanner.nextLine();
            if (currentAvailability == newAvailability) {
                System.out.println("No change in availability status.");
                return;
            }
             if (manager.updateAvailability(id, newAvailability)) {
                 System.out.println("Availability update successful.");
             }
        } catch (InputMismatchException e) {
            System.out.println("Validation Error: Invalid input for availability status.");
            scanner.nextLine();
            return;
        }
    }

    public void setMovieDiscountMenu() {
        int updatedCount = 0;
        for (Cinema movie : manager.shows.values()) {
//            added != null condition so that it doesn't throw null pointer exception for movies that have never been watched
            if (movie.getLastWatchedDate() != null && movie.getLastWatchedDate().isBefore(LocalDate.now().minusMonths(3))) {
                movie.setDiscount(20.0); // Set a 20% discount
                updatedCount++;
            }
        }
        System.out.println("Discount applied to " + updatedCount + " movies that have not been watched in the last 3 months.");
    }

    //watchMovieMenu
    public void watchMovieMenu() {
        System.out.print("Enter Movie ID to watch: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (!manager.movieExists(id)) {
            System.out.println("Movie with ID " + id + " not found!");
            return;
        }
        if (!manager.getMovieAvailability(id)) {
            throw new MovieNotAvailableException("Movie with ID " + id + " is currently unavailable for streaming.");
        }
        Cinema movie = manager.shows.get(id);
        System.out.println("Watching movie: " + movie.getTitle());
        // Simulate watching the movie
        // take input from user for watching date
        String dateStr;
        System.out.print("Enter the date you watched the movie (YYYY-MM-DD) or press Enter for today: ");
        dateStr = scanner.nextLine();
        if (!dateStr.isBlank()) {
            try {
                LocalDate watchedDate = LocalDate.parse(dateStr);
                movie.setLastWatchedDate(watchedDate);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Setting last watched date to today.");
                movie.setLastWatchedDate(LocalDate.now());
            }
        }
        System.out.println("Finished watching movie: " + movie.getTitle());
    }

    public void watchChangeAddedDateMenu() {
        System.out.print("Enter Movie ID to change added date: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (!manager.movieExists(id)) {
            throw new MovieNotFoundException("Movie with ID " + id + " not found!");
        }
        Cinema movie = manager.shows.get(id);
        System.out.println("Current added date: " + movie.getAddedDate());
        System.out.print("Enter new added date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        try {
            LocalDate newAddedDate = LocalDate.parse(dateStr);
            movie.setAddedDate(newAddedDate);
            System.out.println("Added date updated successfully.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    public void removeOldMoviesMenu () {
        int removedCount = 0;
        LocalDate twoYearsAgo = LocalDate.now().minusYears(2);
        Iterator<Map.Entry<Integer, Cinema>> iterator = manager.shows.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, Cinema> entry = iterator.next();
            Cinema movie = entry.getValue();
            if ((movie.getLastWatchedDate() == null || movie.getLastWatchedDate().isBefore(twoYearsAgo))
                    && movie.getAddedDate().isBefore(twoYearsAgo)) {
                iterator.remove();
                removedCount++;
            }
        }
        System.out.println("Removed " + removedCount + " movies that have not been watched and were added over 2 years ago.");
    }

    private Genre promptGenre() {
        System.out.println("Available Genres: " + Arrays.asList(Genre.values()));
        System.out.print("Enter Genre: ");
        String categoryStr = scanner.nextLine().toUpperCase();
        try {
            return Genre.valueOf(categoryStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: Invalid Genre. Please choose from the list.");
            return null;
        }
    }
}
