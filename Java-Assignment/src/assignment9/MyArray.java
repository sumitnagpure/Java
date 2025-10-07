package assignment9;
//Q 2. Write a multi-threaded application that prints an array
//
//Create MyArray class with printArray Method [Use Thread.sleep() while printing array data to simulate multi-threading]
//Class PrintJob implements Runnable and calls printArray() method in the run() method
//Create threads to run PrintJob concurrently.
//Expected Output:
//Thread 1 : 10,20,30,40
//Thread 2 : 10,20,30,40

public class MyArray {
	private int [] array;
	
	public MyArray(int[] array) {
		this.array=array;
	}
	
	//This 'synchronized' keyword ensures that only one thread can access this method at a time.
	public synchronized void printArray() {
		System.out.print(Thread.currentThread().getName()+": ");
		for (int i=0; i<array.length;i++) {
			System.out.print(array[i]);
			if (i<array.length-1) {
				System.out.print(",");
			}
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		System.out.println();
		
	}
}
