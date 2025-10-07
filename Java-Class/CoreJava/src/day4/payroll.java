package day4;

import day5.Employee;
import day5.SalariedEmployee;
public class payroll {
	
	public void displayGrossSalary(Employee e)
	{
		System.out.println("Gross sal for month "+e.calGross());
	}
	public void calculateNetSalary(SalariedEmployee se)
	{
		System.out.println("Net sal for the month "+se);
	}
}
