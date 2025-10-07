package day2;

import day1.Date;
import java.util.Arrays;

public class DemoArray {

	public static void main(String[] args) {

		int [] arr= new int [4];
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		System.out.println(arr);
		System.out.println(arr[0]);
		System.out.println(Arrays.toString(arr));
		
		String [] arr1= new String [4];
		System.out.println(arr1);
		System.out.println(arr1[0]);
		System.out.println(Arrays.toString(arr1));
		
		//using loop to print the squares of array values
		for (int i=0;i<arr.length;i++) {
			System.out.print(arr[i]*arr[i]);
		}
		System.out.print("\n");
		
		//data type var_name :collection
		for (int i:arr) {
			System.out.print(i);
		}
		

		System.out.println("\n Array of Date class \n");
		
		Date [] dates = new Date[2];
		dates[0]=new Date();
		dates[1]=new Date();
		dates[0].setDate(0, null, 0);
	}

}
