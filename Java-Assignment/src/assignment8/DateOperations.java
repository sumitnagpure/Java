package assignment8;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class DateOperations {
	public static void main(String[] args) {
		// 1. calculate age in years, month, and days
		System.out.println("---Age Calculation---");
		LocalDate birthdate = LocalDate.of(1995, 10, 26);
		LocalDate today = LocalDate.now();
		
		Period age = Period.between(birthdate, today);
		long totalDays = ChronoUnit.DAYS.between(birthdate, today);
		
		System.out.println("Age: "+age.getYears()+" years, "
								  +age.getMonths()+" months, "
								  +age.getDays()+" days.");
		
		System.out.println("Total days: "+totalDays);
		System.out.println();
		
		// 2. Compute Programmer's Days without using plusDays
		System.out.println("---Programmer's Day---");
		int currentYear = LocalDate.now().getYear();
		LocalDate programmersDay = LocalDate.ofYearDay(currentYear, 256);
		System.out.println("Programmer's Day ("+currentYear+"): "+programmersDay);
		System.out.println();
		
		// 3. Find all Fridays that fall on the 13th in the current year
		System.out.println("---Friday the 13th");
		System.out.println("Fridays that fall on the 13th in "+currentYear+":");
		for(int month=1;month<=12;month++) {
			LocalDate thirteenth = LocalDate.of(currentYear, month, 13);
			if(thirteenth.getDayOfWeek()==DayOfWeek.FRIDAY) {
				System.out.println(thirteenth);
			};
		}
		
	}
}
