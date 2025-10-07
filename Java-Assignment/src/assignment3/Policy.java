package assignment3;


public class Policy {

//	Develop a Policy class with method displayInsurance() that will display insurance amount for any vehicle.
	
// methods accepts parameter of type vehicle
//it can accept two-wheeler or four-wheeler or any sub class of vehicle.

	
	public void displayDetails(Vehicle v)
	{
		System.out.println("Vehicle details: \n"+ v.toString());		
	}
	public void displayInsurance(Vehicle v) {
		System.out.print("Vehicle Insurance details: ");
		System.out.println(v.calculateInsurance());
	}
	//Pass Rentable Object because only Vehicles which are Rentable will show rent.
	public void displayRent(Rentable r, int hrs)
	{
		System.out.print("Vehicle Rent details: ");
		System.out.println(r.CalcRent(hrs));
	}


	
}