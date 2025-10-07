package day5;

public class StringComp2 {
	public static void main(String [] args) {
		
		String s="PG-";
		String s1="DBDA";
		
		String s2=s1;

		System.out.println("before s1 "+System.identityHashCode(s1));
		System.out.println("before s2 "+System.identityHashCode(s2));
		s1=s+s1;
		System.out.println("after  s "+System.identityHashCode(s));
		System.out.println("after  s1 "+System.identityHashCode(s1));
		System.out.println("after  s2 "+System.identityHashCode(s2));
		System.out.println(s1);
		System.out.println(s2);
		s2="PG-DBDA";
		System.out.println("after  s1 "+System.identityHashCode(s1));
		System.out.println("after  s2 "+System.identityHashCode(s2));

		
	}
}
