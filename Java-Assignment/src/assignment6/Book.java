package assignment6;

public class Book {
	int regno;
	String title;
	boolean isissued;
	
	Book(int regno,	String title, boolean isissued){
		this.regno=regno;
		this.title=title;
		this.isissued=isissued;
	}
	
	public int getRegno() {
		return regno;
	}	
	public void setRegno(int regno) {
		this.regno=regno;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title=title;
	}
	public boolean getisissued() {
		return isissued;
	}
	public void setisissued(boolean isissued) {
		this.isissued=isissued;
	}
	
	public String toString() {
		return regno+", "+""+title+", "+isissued;
	}
	
}
