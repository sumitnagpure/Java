package day1;

public class Date {
	private int day;
	private String month;
	private int year;
	
	public Date()
	{
		day=1;
		month="jan";
		year=2025;
	}
	public Date(int day, String month, int year)
	{
		
	}
	public void setDate(int d, String m, int y)
	{
		day = d;
		month= m;
		year=y; 
	}
	public void displayDate() {
		System.out.println(day+"/"+month+"/"+year);
	}
}
