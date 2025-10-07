package day1;

public class Date1 {
	private int day;
	private String month;
	private int year;
	
	public Date1()
	{
		this(1,"jan",2025);
	}
	public Date1(int day, String month, int year)
	{
		this.day=day;
		this.month=month;
		this.year=year;
	}
	public String toString()
	{
		return day+"/"+month+ "/"+ year;
	} 

}
