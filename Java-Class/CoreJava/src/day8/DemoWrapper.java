package day8;

public class DemoWrapper {
	// Primitive int variable
	int i=10;
	
	// Wrapper Object of Integer class
	//valueOf() is used to assign primitive value to (Wrapper) Integer variable.
	Integer j = Integer.valueOf(i);
	
	//Integer values to primitive
	int k=j.intValue();
	
	//Auto-boxing
	int a = 20;
	Integer b =a;
	
	//Auto-unboxing
	int c = b;

	//Parsing
	String s="11";
	int l=Integer.parseInt(s);
	
//	System.out.println("l"+l);
	int ll=Integer.valueOf(s);
//	System.out.println("ll"+ll);
	
	
	
	Integer y = Integer.valueOf(s);
}
