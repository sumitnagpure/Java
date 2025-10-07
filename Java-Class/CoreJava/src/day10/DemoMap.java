package day10;
//import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public class DemoMap {
	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("one", 100);
		map.put("two", 200);
		map.put("three", 300);
		map.put("one", 400);
				
		System.out.println(map);
		
		
		
	}
}
