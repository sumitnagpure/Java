package assignment3;
public class Admin {

	Admin(){
		
	}
	public static void main(String[] args) {
		/*
		Create class Admin to represent admin tasks -> 
			1.	Printing insurance amount for given vehicle 
			2.	Create Array of vehicles and generate report that displays Insurance 		amount for each vehicle in the array  */
		Vehicle[] v= new Vehicle[2];
		v[0]= new TwoWheeler("M345", "TVS", "RTR160", 170000);
		v[1]= new FourWheeler("X123", "Tata", "Nexon", 1100000);
		
		Policy p = new Policy();
		
		for (Vehicle i: v)
		{
			p.displayDetails(i);
			p.displayInsurance(i);
			p.displayRent(i, 4);
			System.out.println("");
			
		}
	}

}
