package day5;

public class Manager extends SalariedEmployee {
	double allowance;
	public Manager(int id, String name, double basic,double allowance) {
		super(id, name, basic);
		this.allowance=allowance;
	}
	
	public double calGross() {
//		double hra = basic * 0.4;
//		double da = basic * 0.15;
//		return basic + hra+da + allowance;
		return super.calGross() + allowance;
	}
}
