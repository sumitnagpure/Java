package day13;


public class Thread2 implements Runnable{
	//implementing Runnable- will be using this approach
	public void run() {
		
		for (int i=0; i<5;i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
	}
