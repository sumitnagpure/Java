package day5;

public class TestInterface {

	public static void main(String[] args) {

		SalariedEmployee se = new SalariedEmployee(354,"aaa",12000);
		se.ComputeTax();
		
		Manager me = new Manager(342,"bbb", 12000,120);
		me.ComputeTax();

	}

}
