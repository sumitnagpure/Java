package assignment1;

public class Factorial {
	public int Fact(int n)
	{
		if (n==1)
		{
			return 1;
		}
		else
		{
			return n*Fact(n-1);
		}
	}
	public static void main(String[] args) {
		int num=6;
		int n=num;
		int sum=1;
		while (num!=0)
		{
			sum*=num;
			num--;
		}
		System.out.println("\nUsing while loop\n"+sum +" is the factorial of "+n);
		
		
		System.out.println("\nUsing Recursion of Function");
		Factorial fact=new Factorial();
		System.out.println("Factorial of "+n+" is "+fact.Fact(n));
	}
		
	}

