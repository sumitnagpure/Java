package day8;
import java.util.List;
import java.util.ArrayList;

public class DemoGenericList {

	
	public static void main(String[] args) {
		//Declaring and Initializing the List of Integer type.
		List<Integer> lst = new ArrayList<>();
		lst.add(100);
		lst.add(102);
		lst.add(103);
//		lst.add("Java");	Doesn't allow String type due to Type Safety.
		System.out.println(lst);
		

	}
	
	
	

}
