package day13;

public class DemoThread2 {
	public static void main(String[] args) throws InterruptedException {
		
		Thread t3= new Thread(new Runnable(){
			public void run() {
				for (int i=0;i<5;i++) {
					System.out.println(Thread.currentThread().getName()+" "+i);
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		});
		
		t3.start();		
		Runnable r=()-> {
			for(int i=0; i<5;i++) {
				System.out.println(Thread.currentThread().getName()+" "+i);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		};
		
		Thread t4 = new Thread(r);
				t4.start();
	}
}
