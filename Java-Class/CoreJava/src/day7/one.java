package day7;


public class one {

	public static void main(String[] args) {
		;
		String s1 ="hello,good,morning";
//		String s2 ="Banana";
		
		String [] arr = s1.split(",");
		for (String a : arr) {
			System.out.println(a);
		}
		String s3 = String.join(",", arr);
		System.out.println(s3);
		
		boolean ispresent=s3.contains("hello");
		System.out.println(s3+" contains hello:=> "+ispresent);
		
		String sub=s3.substring(2,10);
		System.out.println(sub);
		
		
				
	}

}
