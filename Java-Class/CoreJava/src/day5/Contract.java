package day5;

public class Contract extends Employee{
	protected int rate;
	protected int hrs;
	public Contract(int id, String name, int rate, int hrs) {
		super(id, name);
		this.hrs=hrs;
		this.rate=rate;
	}

	@Override
	public double calGross() 
	{
		return hrs * rate;	
	}

}
