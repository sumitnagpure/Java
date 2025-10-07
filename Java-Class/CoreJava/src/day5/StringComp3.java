package day5;

public class StringComp3 {

	public static void main(String[] args) {
		String s= new String("DBDA");
		String s1=new String("DBDA");
		
		String s2=s1;
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s));
		System.out.println();
		s1=s+s1;
		
		System.out.println(s);
		System.out.println(s1);
		System.out.println(s2);

	}

}
