package assignment9;
// Q.1.Create account class with deposit and withdraw method

// Created a Multi-thread application for concurrent deposit and withdrawal provided:

// a. Amount should be withdrawn only if balance > amount
// b. The withdraw method should wait for deposit if funds are insufficient
// c. After successful deposit withdraw can be completed
public class Account {
	private double balance;
	public synchronized void deposit(double amt) {
		System.out.println(Thread.currentThread().getName()+" is depositing "+amt);
		balance+=amt;
		System.out.println("Current Balance after deposit: "+balance);
		
		//notify any waiting threads (e.g. for withdrawal)
		notifyAll();
	}
	public synchronized void withdraw(double amt) throws InterruptedException {
		while (balance<amt) {
			System.out.println(Thread.currentThread().getName()+" is waiting for funds. Current balance: "+balance);
			wait(); // Wait for a deposit to happen
		}
		
		balance-=amt;
		System.out.println(Thread.currentThread().getName()+" successfully withdrew "+amt+" .New Balance: "+balance);
	}
}
