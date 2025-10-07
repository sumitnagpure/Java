package assignment2;

public class Savings extends Account{

	Savings(String name, double balance) {
		super(name, balance);
	}
	
	void withdraw(double amount)
	{
		if (balance>=10000)
		{
			if (amount>balance)
			{
				System.out.println("Balance is less than withdrawal amount");
			}
			else
			{
				balance-=amount;
				System.out.println("Amount Withdrew: "+amount);
			}
		}
		else 
		{
			System.out.println("Balance is low to proceed for savings account.");
		}
	}
	void deposit(int amount)
	{
		if (amount<100000)
		{
			balance+=amount;			
			System.out.println("Amount deposited: "+amount);
		}
		else
		{
			System.out.println("No Withdrawal for amount over 1 Lakh.");
		}
	}
	
	public static void main(String[] args) {
		Savings s1 = new Savings("Suresh Raina", 10000);
		
		s1.withdraw(200);
		s1.deposit(100000);

	}

}
