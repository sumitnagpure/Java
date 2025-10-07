package assignment4;

public class String_questions {
	//	b. Count no of uppercase/lowercase/special char in a String
	//	c. Check if String is upper case
	//	d. Shift characters of the String to left
	//	e. Implement equals and equalsIngoreCase methods [do not use in-built methods of String class]
	public static void main(String[] args) {
		String s1 = "Acts@Batch#2025";
		CountOccurences(s1);
		isUpper(s1);
		System.out.println(s1+" -> "+ShiftLeft(s1) + " (after Shifting left.)");
		String s4="SUM";
		String s2="Acts";
		System.out.println(s4+".isUpper(): "+isUpper(s4));
		System.out.println(s2+".isUpper(): "+isUpper(s2));
		
		String s3="acts";
		System.out.println(s2+".equals("+s3+"): "+equals(s2, s3));
		System.out.println(s2+".equalsIgnoreCase("+s3+"): "+equalsIgnoreCase(s2, s3));
		
	}
	private static void CountOccurences(String s) {
		//	b. Count no of uppercase/lowercase/special char in a String
		int lower=0;
		int upper=0;
		int special=0;
		
		for (int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if (ch>='A' && ch<='Z') {
				upper++;
			}
			else if ( ch>='a' && ch <='z' ) {
				lower++;
			}
			else {
				special++;
			}
		}
		System.out.println(" Upper: "+upper+"\n Lower: "+lower+"\n Special: "+special);		
	}
	
	private static boolean isUpper(String s) {
	//	c. Check if String is upper case
		for (int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if (!(ch >='A' && ch<= 'Z')) {
				return false;
			}
		}
		return true;
	}
	
	private static String ShiftLeft(String s) {
		//	d. Shift characters of the String to left
		return s.substring(1, s.length()-1)+s.charAt(0);
			
		}
	private static boolean equals(String s1, String s2) {
		//	e. Implement equals method [do not use in-built methods of String class]
			for (int i=0;i<s1.length();) { // use length()
				if (s1.charAt(i)!=s2.charAt(i)) {
					return false;
				}
				else
					return true;
			}
			return false;
		}
	private static boolean equalsIgnoreCase(String s1, String s2) {
		//	e. Implement equalsIngoreCase method [do not use in-built methods of String class]
		String s3=s1.toLowerCase(); String s4=s2.toLowerCase();
		for (int i=0;i<s3.length();) { // use length()
			if (s3.charAt(i)!=s4.charAt(i)) {
				return false;
			}
			else
				return true;
		}
		return false;
		}
}
