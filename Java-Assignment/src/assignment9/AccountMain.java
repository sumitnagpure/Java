package assignment9;
//Q.1.Create account class with deposit and withdraw method
//
//Created a Multi-thread application for concurrent deposit and withdrawal provided:
//
//a. Amount should be withdrawn only if balance > amount
//b. The withdraw method should wait for deposit if funds are insufficient
//c. After successful deposit withdraw can be completed
public class AccountMain {
		public static void main(String[] args) {
			Account account = new Account();
			
			//Thread to perform withdrawals
			Thread withdrawThread = new Thread(()->{
				try {
					account.withdraw(1000);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
				
			},"WithdrawalThread\n" );
			
			Thread depositThread = new Thread(()->{
				try {
					//Simulate a delay before depositing
					Thread.sleep(1000);
					account.deposit(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}				
			},"DepositThread\n");
			
			//Start threads. The withdrawal thread will start first, but will wait.
			withdrawThread.start();
			depositThread.start();
		}
}
