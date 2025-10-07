package day12;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class DemoLocalTimeZone {
	public static void main(String[] args) {
		Set<String> zones = ZoneId.getAvailableZoneIds();
		System.out.println(zones);
		
		ZonedDateTime ist = ZonedDateTime.of(LocalDateTime.now(),ZoneId.of("Asia/Kolkata"));
		System.out.println(ist);
		

		ZonedDateTime londonlocal = ZonedDateTime.of(LocalDateTime.now(),ZoneId.of("Europe/London"));
		System.out.println(londonlocal);
		
		Duration diff= Duration.between(ist, londonlocal);
		System.out.println(diff);
		
		londonlocal=ist.toInstant().atZone(ZoneId.of("Europe/London"));
		
	}
}
