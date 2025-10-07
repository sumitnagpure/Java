package day11;
import java.util.ArrayList;
import java.util.List;

public class DemoLambda {
	public static boolean operateOnNumber(TestNumber func, int obj){
		return func.test(obj);
	}
	public static List<Integer> operateOnNumbers(TestNumber func, List<Integer> nums) {
		List<Integer> filtered = new ArrayList<>();
		for (Integer n:nums) {
			if (func.test(n)) {
				filtered.add(n);
			}
		}
		return filtered;
	}
	public static void main(String[] args) {
//		List<Integer> ilist=new ArrayList<Integer>();
		List<Integer> ilist = List.of(7, 23, 11,12, 14, -10,-9,-8, 9, -98, -76, 76, 55, 44);
		List<Integer> even = operateOnNumbers((n)-> n%2==0, ilist);
		System.out.println("even numbers in the list: "+even+"\n");
		TestNumber primes = (n)->
		{
			{
				if (n<0)
					n=0+((-1)*n);
				System.out.println(n);
			for (int i=2; i<n/2;i++)
				if (n%i==0) {
					return false;
				}
			}
			return true;
		};
		List<Integer> primenos= operateOnNumbers(primes, ilist);
		System.out.println("prime numbers in the list: "+primenos);
		
		
	}

}
