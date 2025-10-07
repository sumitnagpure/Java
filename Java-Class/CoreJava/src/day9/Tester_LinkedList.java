package day9;
import java.util.List;
import java.util.LinkedList;

public class Tester_LinkedList {
	
	public static void main(String[] args) {
		List<Student> students = new LinkedList<Student>();
		
		Student s1= new Student("123", "Sumit", "PG_dbda", 79);
		students.add(s1);
		
		Student s2= new Student("124");
		students.add(s2);
						
		for (Student s:students) {
			System.out.println(s.toString());
		}
	}

}
