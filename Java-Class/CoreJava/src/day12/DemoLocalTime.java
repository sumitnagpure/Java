package day12;

import java.time.Duration;
import java.time.LocalTime;

public class DemoLocalTime {
	public static void main(String[] args) {
		System.out.println();
		LocalTime now= LocalTime.now();
		System.out.println(now);
		
		LocalTime later= LocalTime.of(13, 30);
		
		System.out.println(now.isAfter(later));
		System.out.println(later.isAfter(now));
		
		Duration interval= Duration.between(now, later);
		System.out.println(interval);

		System.out.println("time diff (w/o Part): "+interval.toHours()+" hours, "+interval.toMinutes()+"minutes" );
		System.out.println("time diff (w   Part):  "+interval.toHoursPart()+" hours, "+interval.toMinutesPart()+"minutes" );
		
		System.out.println(now.getHour());
		System.out.println(now.getMinute());
		System.out.println(now.getSecond());
		
		
		
		
		
		
		
		
		
	}
}
