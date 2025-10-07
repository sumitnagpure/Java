package day13;

//import java.util.Iterator;

public class ThreadMethods {
	public static void main(String[] args) {
		Thread t1= new Thread();
		t1.setName("one");
		t1.start();

		Thread t2= new Thread();
		t2.setName("one");
		t2.start();

		System.out.println(t1.isAlive());
		System.out.println(t2.isAlive());
		
		for (int i=0; i<5;i++) {
			System.out.println(Thread.currentThread().getName()+ " "+i);
			if (i==2) {
				Thread.yield(); // Thread ready to give up the CPU
			}
		}
		
		
		try {
			t1.join();
			t2.join();
			}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
			
	}
}
