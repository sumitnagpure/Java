package day9;

import java.util.ArrayList;
import java.util.List;

public class Tester_ArrayList {

	public static void main(String[] args) {
		/*Exception in thread "main" java.lang.IllegalArgumentException: No enum constant day9.Course.DBDA
		at java.base/java.lang.Enum.valueOf(Enum.java:293)
		at day9.Course.valueOf(Course.java:1)
		at day9.Student.<init>(Student.java:13)
		at day9.App.main(App.java:8)*/ 		
//		Student s1= new Student("5052", "Sumit", "dbda", 90);
		
		// Entering String which exists in Enum Class.
		Student s2= new Student("5052", "Sumit", "pg_dbda", 90);
		System.out.println(s2.toString());
		
		List<Student> students = new ArrayList<Student>();
		
		students.add(s2);
		System.out.println(students.equals(students));
//		Student s3 = new Student("123", null, null, 0);
		
		Student s3 = new Student("5052");
		students.add(s3);
		
		System.out.println(students.contains(s3));
		
		for(Student s:students) {
			System.out.println(s.getPrn()+" equals "+s3.getPrn()+": "+s.equals(s3));
		}
	}

}
