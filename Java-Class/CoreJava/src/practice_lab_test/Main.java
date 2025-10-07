package practice_lab_test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Main {
	public static void main(String[] args) {
		
		// Sample data to be used in your main method
		List<Student> students = new ArrayList<>();
		
		// Add sample students with diverse data points
		students.add(new Student("P101", "Alice", 20, "Computer Science", LocalDate.of(2022, 8, 15), 3.8, "Pune"));
		students.add(new Student("P102", "Bob", 21, "Mechanical Engineering", LocalDate.of(2023, 7, 10), 3.2, "Mumbai"));
		students.add(new Student("P103", "Charlie", 19, "Computer Science", LocalDate.of(2023, 8, 20), 4.0, "Delhi"));
		students.add(new Student("P104", "David", 22, "Electronics", LocalDate.of(2022, 9, 5), 3.5, "Pune"));
		students.add(new Student("P105", "Eve", 20, "Mechanical Engineering", LocalDate.of(2023, 7, 10), 3.9, "Bangalore"));
		students.add(new Student("P106", "Frank", 21, "Computer Science", LocalDate.of(2022, 8, 15), 3.1, "Mumbai"));
		students.add(new Student("P107", "Grace", 20, "Electronics", LocalDate.of(2023, 9, 25), 3.7, "Delhi"));
		students.add(new Student("P108", "Heidi", 23, "Computer Science", LocalDate.of(2023, 8, 20), 2.9, "Pune"));
		students.add(new Student("P109", "Ivan", 20, "Mechanical Engineering", LocalDate.of(2022, 7, 10), 3.6, "Hyderabad"));
		students.add(new Student("P110", "Judy", 21, "Computer Science", LocalDate.of(2023, 8, 20), 3.9, "Pune"));
		
		for(Student s:students) {
			System.out.println(s.toString());
		}
	}
}
