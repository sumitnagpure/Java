package day12;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
//import java.time.temporal.ChronoUnit;
//import java.time.temporal.TemporalUnit;

public class DemoDateTime {
	public static void main(String[] args) {
		LocalDateTime dt = LocalDateTime.now();
		System.out.println(dt);
		
		LocalDate today = LocalDate.now();
		
		LocalDateTime dt1 = today.atTime(LocalTime.of(12, 0));
		System.out.println(dt1);
		LocalTime noon = LocalTime.NOON;
		System.out.println(noon);
		
		
	}
}
