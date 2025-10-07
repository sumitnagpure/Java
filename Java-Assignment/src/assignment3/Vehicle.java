package assignment3;

public abstract class Vehicle implements Rentable{
	
	String registration_no; //MZ01T2794
	String make; 			//Tata
	String model; 			//Safari
	double price;			//1500000
	
	Vehicle(String registration_no, String make,String model,double price){
		this.registration_no=registration_no;
		this.make=make;
		this.model=model;
		this.price=price;
	}
	
	public String toString()
	{
		return "";
	}
	public abstract double calculateInsurance();

	public abstract int CalcRent(int i);
	
}
