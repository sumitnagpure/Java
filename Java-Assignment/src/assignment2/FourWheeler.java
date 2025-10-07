package assignment2;

public class FourWheeler extends Vehicle{
	double insurance;
	FourWheeler(String registration_no, String make, String model, double price) {
		super(registration_no, make, model, price);
	}
	public double calculateInsurance()
	{
		return price*0.10;
	}

}
