package day12;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
//import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class DemoLocalDate {

	public static void main(String[] args) {
		LocalDate today = LocalDate.now();
		System.out.println(today);
		
		LocalDate diwali = LocalDate.of(2025, 10, 20);
		System.out.println();
		boolean isbefore= today.isBefore(diwali);
		System.out.println(isbefore);
		
		Period timeleft = today.until(diwali);
		System.out.println("time left for Diwali: "+timeleft.getYears()+" years,"+
						   timeleft.getMonths()+" months, "+timeleft.getDays()+" days");
		
		diwali.getDayOfWeek();
		diwali.getDayOfMonth();
		diwali.getDayOfYear();
		diwali.getMonthValue();
		diwali.getMonth();
		
		today.plusDays(10);
		today.plusMonths(1);
		today.plusWeeks(2);
		today.plusYears(1);
		
		today.minusDays(2);
		today.minusMonths(1);
		today.minusWeeks(1);
		today.minusYears(1);
		
		today.plus(2, ChronoUnit.DAYS);
		
		
		LocalDate start=LocalDate.of(2025,1,1);
		LocalDate end=LocalDate.of(2025,1,1);
		
		Stream<LocalDate> wholeyear= start.datesUntil(end);
		Predicate<LocalDate> firstsunday= (d) -> d.getDayOfMonth()==1
				&& d.getDayOfWeek().equals(DayOfWeek.SUNDAY);
		
		wholeyear.filter(firstsunday).forEach(System.out::println);
		System.out.println("-------------\n");
		
		LocalDate firstdayofnextmonth = diwali.with(TemporalAdjusters.firstDayOfMonth());
		System.out.println(firstdayofnextmonth);
		
		LocalDate secondsat = diwali.with(TemporalAdjusters.dayOfWeekInMonth(2,DayOfWeek.SATURDAY));
		System.out.println(secondsat);
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
