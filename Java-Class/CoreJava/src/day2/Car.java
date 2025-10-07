package day2;

public class Car{
	private String make; 	//Tata
	private String model;  	//Safari
	private double price;  	//1500000
	public Car(){
		this("Tata" , "Safari" , 1500000);
	}
	
	public Car( String make, String model, double price)
	{
		this.make=make;
		this.model=model;
		this.price=price;
	}

		//setMethods
	public void setMake(String make)
	{
		this.make=make	;
	}
	public void setModel(String model)
	{
		this.model = model;
	}
	public void setPrice(double price)
	{
		this.price = price;
	}

		//getMethods
	public String getMake()
	{
		return "Car Company: " +make ;
	}
	public String getModel()
	{
		return "Car Model: " +model ;
	}
	public String getPrice()
	{
		return "Car Price: " +price ;
	}
		//toString() Method 
	public String toString()
	{
		return "Car is : "+make+" "+model+" at "+price;
	}
}