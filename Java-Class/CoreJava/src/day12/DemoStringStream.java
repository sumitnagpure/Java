package day12;
import java.util.*;
public class DemoStringStream {

	public static void main(String[] args) {
		
		List<Employee> emplist = EmployeeCollection.getEmployeeData();
		System.out.println(emplist);
//		Stream<Employee> stream = emplist.stream();
		
		Comparator<Employee> byname = Comparator.comparing(Employee::getName);
		emplist.stream().sorted(byname).forEach(System.out:: println);

		System.out.println("------------------");
//		Stream<Employee> stream = emplist.stream();
		Comparator<Employee> bydept = Comparator.comparing(Employee::getDepartment);
		emplist.stream().sorted(bydept).forEach(System.out:: println);
		
	}

}
