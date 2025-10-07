package day13;


public class Thread1 extends Thread{
	//we will not be using this way, instead we will use Runnable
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
