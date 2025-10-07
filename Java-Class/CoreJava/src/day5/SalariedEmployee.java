package day5;

public class SalariedEmployee extends Employee implements TaxPayer {
	double basic;
	public SalariedEmployee(int id, String name, double basic) {
		super(id, name);
		this.basic=basic;
	}
	public double calGross() {
		double hra = basic*.40;
		double da = basic*.15;
		
		return basic+hra+da;
	}
	public double calculateNet()
	{
		double pf = calGross()*0.12;
		return calGross()-pf;
		
	}
	public void ComputeTax() {
		System.out.println("Implemented in Salaried Employee.");
		System.out.println(calculateNet());
		
	}
	
	
	

}
