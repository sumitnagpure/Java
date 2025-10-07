package day6;

public class Stringg {
	public static void main(String [] args) {
		
		String name="Hello";
		System.out.println(name.length()); 		//Returns length of str (starts at 1)
		System.out.println(name.charAt(1));		//Returns Char at index 2
		System.out.println(name.indexOf('l'));	//Returns index of given ch
		System.out.println(name.lastIndexOf('l')); //Return last index of ch
		System.out.println(name.isEmpty());		//Checks whether String is empty
		
		System.out.println("");
		
		String s1 ="hello";
		String s2 ="HELLO";
		
		System.out.println("s1.equals(s2)  \t\t:"+s1.equals(s2));
		System.out.println("equalsIgnoreCase(s2)  \t:"+s1.equalsIgnoreCase(s2));
		System.out.println("s1.compareTo(s2)  \t:"+s1.compareTo(s2));
		
		String text="Hello World";
		System.out.println(text+".toUpperCase() \t: "+text.toUpperCase());
		System.out.println(text+".toLowerCase() \t: "+text.toLowerCase());
		System.out.println(text+".trim() \t\t: "+text.trim());
		System.out.println(text+".replace('l', 'x') \t:"+text.replace('l', 'x'));
		
	}
}
