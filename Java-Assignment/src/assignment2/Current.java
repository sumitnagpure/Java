package assignment2;

public class Current extends Account{
	Current(String name, double balance) {
		super(name, balance);
	}

	void withdraw(double amount)
	{
		if (amount>balance && amount >50000)
		{
			System.out.println("Either Balance is less than withdrawal amount\n or the amount to be withdrawn is more than 50,000.");
		}
		else
		{
			balance-=amount;
			System.out.println("Amount Withdrew: "+amount);
		}
	}
	void deposit(int amount)
	{
		if (amount<500000)
		{
			balance+=amount;
			System.out.println("Amount deposited: "+amount);
		}
		else
		{
			System.out.println("The amount you are withdrawing is more than 5 Lakhs");
		}
	}
	public static void main(String[] args) {
		
		Current c1=new Current("Jiraya",50000);
		
		c1.withdraw(500000);
		c1.deposit(1000);
	}

}
