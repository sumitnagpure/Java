package assignment3;

public class FourWheeler extends Vehicle{
	double insurance;
	FourWheeler(String registration_no, String make, String model, double price) {
		super(registration_no, make, model, price);
	}
	public String toString()
	{
		return "Registration details: "+registration_no+ //MZ01T2794
				"\nMake: "	+	make+ 			//Tata
				"\nModel: " +	model+ 			//Safari
				"\nPrice: " +	price;
	}
	public double calculateInsurance()
	{
		return price*0.10;
	}
	
//	For four wheelers the rent is rs. 500 per hour max upto 3 hrs, after that late fee of rs 200 per hour
	@Override
	public int CalcRent(int i) {
		if (i>3)
		{
			return ((i-3)*200)+(3*(500));
		}
		else if (0<i && i<3)
		{
			return i*500;
		}
		else
			return 0;
		
	}

}
