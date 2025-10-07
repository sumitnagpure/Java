package day5;

public class Student implements Writable, Printable{
	static int count=0; //total student objects;
	
	String name = new String();
	int rollno;
	double total_marks;
	static double avg;
	//Default Constructor
	public Student() 
	{
		this.rollno=++count;
	}
	//Parameterized Constructor
	public Student(String name, double total_marks) 
	{
		this.name=name;
		this.rollno=++count;
		this.total_marks=total_marks;
	}
	//Set Method for Student Class
	public void setName(String name)
	{
		this.name=name;
	}
	public void setTotalMarks(double total_marks)
	{
		this.total_marks=total_marks;
	}
	//Get Method for Student Class
	public String getName() {
		return name;
	}
	public int getRollNo() {
		return rollno;
	}
	public double getTotalMarks() {
		return total_marks;
	}
	public String getPercentage()
	{
		return getTotalMarks()*100/100+"%";

	}
	
	//toString Method
	public String toString()
	{
		return "Name: "+name+" has roll no "+rollno+" and total marks "+total_marks;
	}
	
	public void displayStudentCount()
	{
		System.out.println("Total Students in class: "+count);
	}
	@Override
	public void print() {
		System.out.println("print");
		
	}
	@Override
	public void test() {
		// TODO Auto-generated method stub
		Writable.super.test();
	}
	@Override
	public void write() {
		System.out.println("write");
		
	}
	

}

