package day13;
import java.util.Queue;
import java.util.ArrayDeque;

public class MyQueue {

	Queue<String> queue;
	
	public MyQueue(){
		queue = new ArrayDeque<>(1);
	}
	void setValue(String value){
		queue.add(value);
		System.out.println("Data added");
	}
	
	String getValue() {
		return "Data: "+queue.remove();
	}
}
