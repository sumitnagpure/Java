package assignment2;

public class TwoWheeler extends Vehicle{

	double insurance;
	TwoWheeler(String registration_no, String make, String model, double price)
	{
		super(registration_no, make, model, price);
		
	}

	public double calculateInsurance()
	{
		return price*0.05;
	}

	


}
