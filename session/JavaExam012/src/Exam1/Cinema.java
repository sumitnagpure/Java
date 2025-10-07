package Exam1;
import java.time.LocalDate;

//Movie class representing a movie entity
public class Cinema {

 // Movie class Structure
 private int id;
 private String title;
 private Genre genre;
 private int releaseYear;
 private LocalDate addedDate;
 private boolean availabilityStatus;
 private double price;
 private double discount;
 private LocalDate lastWatchedDate;
 private static int idCounter;

 static {
     idCounter = 1; // Initialize the static counter
 }

 // Constructor
 public Cinema(String title, Genre genre, int releaseYear, double price, boolean availabilityStatus) {
     this.id = idCounter++;
     this.title = title;
     this.genre = genre;
     this.releaseYear = releaseYear;
     this.addedDate = LocalDate.now();
     this.availabilityStatus = availabilityStatus;
     this.price = price;
     this.discount = 0.0;
     this.lastWatchedDate = null; // Not watched yet
 }

 // Getters
 public int getId() {
     return id;
 }

 public String getTitle() {
     return title;
 }

 public Genre getGenre() {
     return genre;
 }

 public int getReleaseYear() {
     return releaseYear;
 }

 public LocalDate getAddedDate() {
     return addedDate;
 }

 public boolean isAvailable() {
     return availabilityStatus;
 }

 public double getPrice() {
     return price;
 }

 public double getDiscount() {
     return discount;
 }

 public LocalDate getLastWatchedDate() {
     return lastWatchedDate;
 }

 // Setters
 public void setAvailabilityStatus(boolean newAvailability) {
     this.availabilityStatus = newAvailability;
 }

 public void setDiscount(double v) {
     if (v < 0.0 || v > 100.0) {
         throw new IllegalArgumentException("Discount must be between 0.0 and 100.0.");
     }
     this.discount = v;
 }

 public void setAddedDate(LocalDate newAddedDate) {
     this.addedDate = newAddedDate;
 }

 // Calculate current price after discount
 public double getCurrentPrice() {
     return price * (1 - discount / 100.0);
 }

 // Overriding toString for display
 @Override
 public String toString() {
     return String.format(
             "ID: %s | Title: %s | Genre: %s | Release Year: %s | Price: %.2f INR | Added Date: %s | Last Watched Update: %s | Discount: %.2f%% | Current Price: %.2f INR | Available: %s",
             id, title, genre, releaseYear, price, addedDate, lastWatchedDate, discount, getCurrentPrice(), availabilityStatus);
 }

 public void setLastWatchedDate(LocalDate now) {
     this.lastWatchedDate = now;
 }
}