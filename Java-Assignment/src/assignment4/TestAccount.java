package assignment4;

public class TestAccount {

	public static void main(String[] args) {
		;
		try {
			Account a = new Account("Sumit");
			a.deposit(-1);
		}
		catch(Exception e) {
			System.out.println(e);;
		}
		
		System.out.println();
		try {
			Account a = new Account("Sumit");
			a.withdraw(100);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
