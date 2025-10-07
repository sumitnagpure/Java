package assignment3;

public class TwoWheeler extends Vehicle{
	
	public String toString()
	{
		return "Registration details: "+registration_no+ //MZ01T2794
				"\nMake: "	+	make+ 			//Tata
				"\nModel: " +	model+ 			//Safari
				"\nPrice: " +	price;
	}
	
	double insurance;
	TwoWheeler(String registration_no, String make, String model, double price)
	{
		super(registration_no, make, model, price);
		
	}

	public double calculateInsurance()
	{
		return price*0.05;
	}

//	For two wheelers the rent is rs. 300 per hour max upto 3 hrs, after that late fee of rs 100 per hour
	@Override
	public int CalcRent(int i) {
		if (i>3)
		{
			return ((i-3)*100)+(3*(300));
		}
		else if (0<i && i<3)
		{
			return i*300;
		}
		else
			return 0;
		
	}
}
