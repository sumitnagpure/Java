package assignment2;

class Account {
	int account_no;
	String name;
	double balance;
	
	static int ac_no=0;
	Account(String name,double balance)
	{
		this.account_no=++ac_no;
		this.name=name;
		this.balance=balance;
	}
	
	void withdraw(double amount)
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
	void deposit(int amount)
	{
		balance+=amount;
		System.out.println("Amount deposited: "+amount);
	}
}
