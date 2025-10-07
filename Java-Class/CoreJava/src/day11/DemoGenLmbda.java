package day11;
import java.util.ArrayList;
import java.util.List;

public class DemoGenLmbda {

	public static <T> boolean operateOnObject(TestObjects<T> func, T obj){
		return func.test(obj);
	}
	public static <T> List<T> operateOnObject1(TestObjects<T> func, List<T> obj){
		
		List<T> filtered = new ArrayList<T>();
		for (T o : obj) {
			if(func.test(o))
				filtered.add(o);
		}
		return filtered;
	}
	public static void main(String[] args) {
		
		List<String> colors= List.of("red","yellow","green","blue","pink","emerald");

		boolean issub= operateOnObject((s)-> s.contains("lambda"), "lambda is powerful");
		System.out.println(issub);
		
		List<String> shortList= operateOnObject1((s)-> s.length()<5, colors);
		System.out.println(shortList);
	
	}
}
