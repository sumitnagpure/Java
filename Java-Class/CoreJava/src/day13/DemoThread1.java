package day13;

public class DemoThread1 {
	public static void main(String[] args) throws InterruptedException {
		//extended Thread Class object creation
		Thread t1= new Thread1();
		//Thread1 t1= new Thread1(); this is also correct
		t1.start();
		
		Thread t2 = new Thread(new Thread2());
		//since definition -> Thread(Runnable) we need to add Thread2 object
		t2.start();
		
		for (int i=0; i<5;i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
//			Thread.sleep(10);
		}		
	}
}
