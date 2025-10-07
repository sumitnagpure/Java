package assignment9;
//Q 2. Write a multi-threaded application that prints an array
//
//Create MyArray class with printArray Method [Use Thread.sleep() while printing array data to simulate multi-threading]
//Class PrintJob implements Runnable and calls printArray() method in the run() method
//Create threads to run PrintJob concurrently.
//Expected Output:
//Thread 1 : 10,20,30,40
//Thread 2 : 10,20,30,40

public class PrintJob implements Runnable{
	private MyArray myArray;
	public PrintJob(MyArray myArray) {
		this.myArray=myArray;
	}
	
	public void run(){
		myArray.printArray();
	}
}
