package day5;

public abstract class Employee {
	
	int id; 
	String name;
	public Employee(int id, String name)
	{
		this.id=id;
		this.name=name;
	}
	public abstract double calGross();

	public String toString()
	{
		return "Employee Id : " + id + ", Name : " + name;
	}
}
