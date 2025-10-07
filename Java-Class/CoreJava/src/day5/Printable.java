package day5;

public interface Printable {
	void print();
	
	default void test()
	{
		System.out.println("Default behaviour of Writable");
	}
}
