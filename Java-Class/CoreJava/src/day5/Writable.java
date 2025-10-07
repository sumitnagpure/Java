package day5;

public interface Writable {
	void write();
	default void test()
	{
		System.out.println("Default behaviour of Writable");
	}
}
