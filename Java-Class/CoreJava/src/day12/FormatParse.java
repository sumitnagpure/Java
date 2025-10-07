package day12;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatParse {
	public static void main(String[] args) {
		LocalDateTime now = LocalDateTime.now();
		System.out.println(now);
		
		String nowstr=now.format(DateTimeFormatter.ofPattern("dd/MM/YYYY"));
		System.out.println("now in str: "+nowstr);
		
		nowstr=now.format(DateTimeFormatter.ofPattern("dd/MM/YYYY hh:mm a"));
		System.out.println("now in str: "+nowstr);
		
		nowstr=now.format(DateTimeFormatter.ofPattern("E, dd/M/YYYY"));
		System.out.println("now in str: "+nowstr);
		
		String mydatestr="23/09/2025 12:32 pm";
		
		LocalDateTime dto= LocalDateTime.parse(mydatestr, DateTimeFormatter.ofPattern("dd/mm/yyyy"));
		System.out.println(dto);
		
		
	}
}
