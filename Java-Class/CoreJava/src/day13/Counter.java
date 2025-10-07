package day13;

public class Counter {

	
	int count;
	public Counter() {
		count=0;
	}
	synchronized void increment() {
//	void increment() {
		count++;
	}
	synchronized int getCount() {
//	int getCount() {
		return count;
	}
}
