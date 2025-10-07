package assignment1;

public class Department {

	Student[] students;

			public Department(Student[] students) {
				this.students = students;
			}
	public void displayStudent()
	{
		for (int j=0;j<students.length;j++)
		{

			System.out.println(students[j].toString());
		}
	}
	public double getAvgMarks()
	{
		double total=0;
		for (int j=0;j<students.length;j++)
		{
			total+=students[j].getTotalMarks();
		}
		
		return total/students.length;		
	}
	
	public static void main(String[] args) {
			
		Student[] starr = new Student[3];
		starr[0] = new Student("AA",99);
		starr[1] = new Student("BB",97);
		starr[2] = new Student("BB",95);
		Department d =new Department(starr);
		
//		Student s1 = new Student("AA",99);
//		Student s2 = new Student("BB",97);
//		Student s3 = new Student("BB",95);
		
//		d.addStudent(s1);
//		d.addStudent(s2);
//		d.addStudent(s3);
		
		d.displayStudent();
		
		System.out.println("Average Marks: "+d.getAvgMarks());
		
		System.out.println(d.students[0].getPercentage());
		
		
	}

}
