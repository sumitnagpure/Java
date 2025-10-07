package assignment4;
// 1. For Account class
// Implement deposit and withdraw methods
// Identify possible exceptions and create Customer exception classes for the same
// Display meaningful error messages
public class Account 
{
	static int count=0;
	int accno;
	String name;
	int balance;
	
	Account(String name)
	{
		this.accno=++count;
		this.name=name;
		this.balance=0;
	}
	
	public void withdraw(int amt) throws InsufficientBalanceException, NegativeAmount
	{
		System.out.println("start withdraw "+amt+" for balance: "+balance);
		if (balance <amt)
		{
			throw new InsufficientBalanceException("Insufficient Balance");
		}
		else if (amt<0)
		{
			throw new NegativeAmount("Amount is negative");
		}
		else {
			balance-=amt;
			System.out.println("Amount withdrawn: "+amt+"\n New Balance:"+balance);
		}
			
	}
	public void deposit(int amt) throws NegativeAmount
	{
		System.out.println("start deposit "+amt+" for balance: "+balance);
		if (amt<0)
		{
			throw new NegativeAmount("Amount is negative");
		}
		else {
			balance+=amt;
			System.out.println("Amount deposited: "+amt+"\n New Balance:"+balance);
		}
	}
	// Get Methods
	public int getAccno() {
		return accno;
	}
	public String getName() {
		return name;
	}
	public int getBalance() {
		return balance;
	}
	// Set Methods
	public void setAccno(int accno) {
		this.accno=accno;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setBalance(int balance) {
		this.balance=balance;
	}
}
