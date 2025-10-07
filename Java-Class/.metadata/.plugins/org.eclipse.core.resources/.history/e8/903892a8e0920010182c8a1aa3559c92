package assignment4;

import java.util.Arrays;

public class Anagram {
	//	Check if two Strings are anagram
	public static void main(String[] args) {
			String s1 = "loasf";
			String s2 = "olaf";
			System.out.println(s1+" and "+s2+": "+checkAnagram(s1,s2));
	}
	private static boolean checkAnagram(String s1, String s2)
	{
//			if (s1.length()!=s2.length())
//			{
//				return false;
//			}
//			else
			{
				char [] arr1= s1.toCharArray();
				char [] arr2= s2.toCharArray();
				Arrays.sort(arr1);
				Arrays.sort(arr2);
				return Arrays.equals(arr1, arr2);
//				if (arr1.toString().compareTo(arr2.toString())==0)
//				{
//					isAnagram=1;
//				}
			}
//			
//			if (isAnagram==1) {
//				System.out.println(s1+" and "+s2+" are anagrams.");
//			}
//			else
//			{
//				System.out.println(s1+" and "+s2+" are not anagram.");
//			}
	}

}
