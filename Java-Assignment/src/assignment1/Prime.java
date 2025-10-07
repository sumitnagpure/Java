package assignment1;

public class Prime {

	public static void main(String[] args) {
		
		int num=17;
		int is_prime=1;
		
		for (int i=2;i<num/2;i++) {
			if (num%i==0)
			{
				is_prime=0;
			}
			
		}
		if (is_prime==1){
			System.out.println(num +" is a Prime.");
		}
		else {
			System.out.println(num +" is not Prime.");
		}

	}

}
