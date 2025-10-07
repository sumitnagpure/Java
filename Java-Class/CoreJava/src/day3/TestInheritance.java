package day3;

public class TestInheritance {

	public static void main(String[] args) {
		
		Base b = new Base();
		b.test();
		int id = b.getID();
		System.out.println(id);
		
		Extended1 ex1 = new Extended1();
		ex1.test();
		
	}

}
