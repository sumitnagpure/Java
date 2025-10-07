package assignment9;
//Q 2. Write a multi-threaded application that prints an array
//
//Create MyArray class with printArray Method [Use Thread.sleep() while printing array data to simulate multithreading]
//Class PrintJob implements Runnable and calls printArray() method in the run() method
//Create threads to run PrintJob concurrently.
//Expected Output:
//Thread 1 : 10,20,30,40
//Thread 2 : 10,20,30,40

public class PrintMain {
	public static void main(String[] args) {
		int[] data = {10,20,30,40};
		MyArray myArray = new MyArray(data);
		
		//Create two runnable tasks that use the same MyArray instance
		Runnable job1 = new PrintJob(myArray);
		Runnable job2 = new PrintJob(myArray);
		
		//Create twi threads and assign the jobs
		Thread t1 = new Thread(job1, "Thread 1");
		Thread t2 = new Thread(job2, "Thread 2");
		
		//Start the threads. Due to synchronization, they will run one after the other.
		t1.start();
		t2.start();
	}
}
