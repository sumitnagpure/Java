package day5;

public class StringComp1 {
	public static void main(String args[])
	{
		
		String s1 ="DBDA";
		String s2 ="DBDA";
		
		if (s1==s2)
			if (s1==s2)
			{
				System.out.println("String S1 and s2 are equal");
			}
			else{
			System.out.println("String S1 and s2 are not equal");
			}

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		
		System.out.println("\nUsing new keyword: ");
		String s3 = new String ("DBDA");
		String s4 = new String ("DBDA");
		
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s1.equals(s4));
		System.out.println(System.identityHashCode(s3));
		System.out.println(System.identityHashCode(s4));
		
	}
}
