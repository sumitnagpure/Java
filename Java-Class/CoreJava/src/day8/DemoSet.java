package day8;
import java.util.HashSet;
import java.util.Iterator;
public class DemoSet {

	public static void main(String[] args) {
		//We are declaring HashSet with String type.
		HashSet<String> set = new HashSet<String>();
		//Adding elements in the HashSet
		set.add("one");
		set.add("two");
		set.add("three");
		set.add("four");
		set.add("five");
		//removing element from List
		System.out.println(set);
		set.remove("three");
		System.out.println(set);
		//contains() method used
		boolean ispresentthree = set.contains("three");
		boolean ispresentfour = set.contains("three");
		System.out.println(ispresentthree);
		System.out.println(ispresentfour);
		
		//Since Set are Unordered, indexing can't be used.
		//using for each loop
		System.out.println("________for-each-loop__________\n");
		for (String s:set) {
			System.out.println(s);
		}
		//
		System.out.println("___________Iterator____________\n");
		Iterator<String> it = set.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
	}
}
