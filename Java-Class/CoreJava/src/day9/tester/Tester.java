package day9.tester;
import java.util.Scanner;

public class Tester {
	public static void main(String[] args) {
		boolean loop=true;
		Scanner sc = new Scanner(System.in);
		
		while (loop) {
			String menu="\t\t 1. Add Student."
					+ "\n\t\t 4. Update Student"
					+ "\n\t\t 3. Display All Students"
					+ "\n\t\t 3. Display by PRN"
					+ "\n\t\t 2. Delete by PRN"
					+ "\n\t\t 5. Update Name"
					+ "\n\t\t 6. Update Course"
					+ "\n\t\t 7. Update marks"
					+ "\n\t\t 8. Exit"
					+ "\n______________                             _______________"
					+  "\n              \\___________________________/";
			System.out.println("              ___________________________\n_____________/ Student Management System \\________________\n");
			System.out.println(menu);
			int use=sc.nextInt();
			
			switch(use) {
			case 1:
			{
			
				break;
			}
			case 2:
			{
				
				break;
			}
			case 3:
			{
				
			}
			case 4:
			{
				
			}
			case 5:
			{
				
			}
			case 6:
			{
				
			}
			case 7:
			{
				
			}
			case 8:
			{
				
			}
			default:
				break;
			
			}
		}
		sc.close();
	}
}
