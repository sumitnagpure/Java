package day8;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class DemoList {

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List lst = new ArrayList<>(); // Here it is showing warning because we have not specified the type for the list
		int a=100;
		lst.add(a);
		lst.add("Java");
		lst.add('j');
		lst.add(true);
		lst.add("Java");
		lst.add(2.2);
		// Printing the list.
		System.out.println("List created:    "+lst);
		
		System.out.println("\nBefore removing: "+lst);
		// removing element from the list.
		System.out.println("removing \"Java\": "+lst.remove("Java"));
		System.out.println("After removing:  "+lst);

		// Using for loop to iterate in the list.
		System.out.println("\n__________for_loop____________\n");
		for (int i = 0; i < lst.size(); i++) {
			System.out.println(lst.get(i));
		}

		// Using the for each loop to iterate in the list.
		System.out.println("________for-each-loop__________\n");
		for (Object o:lst) {
			System.out.println(o);
		}
		
		// Using Iterator to iterate in the list.
		System.out.println("___________Iterator____________\n");
		Iterator it = lst.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		
	}

}
