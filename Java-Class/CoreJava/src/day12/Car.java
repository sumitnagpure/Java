package day12;
//Reflection 
public class Car {
	private int regno;
	private String model;
	
	public Car(int regno, String model) {
		this.regno=regno;
		this.model=model;
	}
	@SuppressWarnings("unused")
	private void privateMethod() {
		System.out.println("This is a private method");
	}
	public String toString() {
		return "Regno: "+regno+", Model: "+model;
	}
	public static void staticMethod() {
		System.out.println("static method");
	}
	public void setValues(int regno, String model) {
		this.regno=regno;
		this.model=model;
		System.out.println("Values set.");
	}
	
}
