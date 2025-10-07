package day9;

public class Student {
	String prn;
	String name;
	Course course;
	double marks;
	
	public Student(String prn, String name, String course, double marks) {
		super();
		this.prn = prn;
		this.name = name;
		this.course = Course.valueOf(course.toUpperCase()); //pg_dbda=>PG_DBDA
		this.marks = marks;
	}
	public Student(String prn) {
		this.prn=prn;
	}
		
	@Override
	public String toString() {
		return "Student [prn= "+prn+", name: "+name+", course: "+course+", marks: "+marks+" ]";
	}

	public boolean equals(Object obj) {
		
		if (obj instanceof Student) {
			Student s = (Student) obj;
			return this.getPrn().equals(s.getPrn());
		}
		
		return false;
	}
	
	public String getPrn() {
		return prn;
	}
	public void setPrn(String prn) {
		this.prn = prn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course.name();
	}
	public void setCourse(String course) {
		this.course = Course.valueOf(course);
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	
}
