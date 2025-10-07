package day13;

public class CounterJob implements Runnable{
	Counter c = new Counter();
	@Override
	public void run() {
		for (int i=0;i<50;i++) {
			c.increment();
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(c.getCount());
		}}}
//public class CounterJob implements Runnable {
//    private int count = 0;
//    // An object to be used for the lock
//    private final Object lock = new Object();
//    @Override
//    public void run() {
//        // Correctly using a synchronized block to protect the shared resource (count)
//        synchronized (lock) {
//            for (int i = 0; i < 1000; i++) {
//                count++;
//            }
//            System.out.println("Final count: " + count);
//        }
//    }
//}