package day7;

import java.io.File;
import java.io.IOException;

public class Math {
public static void createFile(File f) throws IOException
{
	if (!f.exists())
	{
		f.createNewFile();
	}
}
	
public static void divide(String [] nums) throws ArrayIndexOutOfBoundsException, NumberFormatException, ArithmeticException
{
		int dividend=Integer.parseInt(nums[0]); 
		int divisor=Integer.parseInt(nums[1]);
		
		int result=dividend/divisor;
		System.out.println(result);	
		
}
public static void main (String args [])
{
	divide(args);
//	createFile(null);
}
}
