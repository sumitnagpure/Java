package practice_lab_test;
import java.time.LocalDate;

public class Student {
	private String Prn;
	private String name;
	private int age;
	private String course;
	private LocalDate enrollmentDate;
	private double gpa;
	private String city;
	
	Student(
			String Prn, String name, int age, String course, LocalDate enrollmentDate, double gpa, String city){
		this.Prn=Prn;
		this.name=name;
		this.age=age;
		this.course=course;
		this.enrollmentDate=enrollmentDate;
		this.gpa=gpa;
		this.city=city;
	}
	public String 	getPrn() { return Prn; }
	
	public String 	getName() { return name; }
	public void 	setName(String name) { this.name=name; }
	
	public void 	setAge(int age) { this.age=age; }
	public int 		getAge() { return age; }
	
	public String 	getCourse() {	return course;	}
	public void 	setCourse(String course) { this.course=course; }
	
	public LocalDate getEnrollmentDate() {return enrollmentDate; }
	public void setEnrollmentDate(LocalDate e) { this.enrollmentDate=e;	}
	
	public void 	setgpa(double gpa) { this.gpa=gpa; }
	public double 	getGpa() {return gpa;	}
	
	public void 	setCity(String city) { this.city=city;}
	public String 	getCity() {return city;}
	
	public String toString() {
	    return "Student{" +
	            " Prn='" + Prn + '\'' +
	            ", name='" + name + '\'' +
	            ", age=" + age +
	            ", course='" + course + '\'' +
	            ", enrollmentDate=" + enrollmentDate +
	            ", gpa=" + gpa +
	            ", city='" + city + '\'' +
	            '}';
	 }
	
}
