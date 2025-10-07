package assignment8;

import java.util.Objects;
import java.util.Set;

public class Article {
	private int srno;
	private String subject;
	private int yearOfPublishing;
	private int noOfViews;
	private Set<String> categories;
	
	Article(int srno, String subject, int yearOfPublishing, int noOfViews, Set<String> categories){
		this.srno=srno;
		this.subject=subject;
		this.yearOfPublishing=yearOfPublishing;
		this.noOfViews=noOfViews;
		this.categories=categories;
	}
	public int getSrno() {return srno;}
	public String getSubject() {return subject;}
	public int getYearOfPublishing() {return yearOfPublishing;}
	
	public int getNoOfViews() {return noOfViews;}
	public Set<String> getCategories(){return categories;}
	
	public String toString() {
		return "Article{"+
			   "srno"+srno+
			   ", subject="+subject+
			   ", year="+yearOfPublishing+
			   ", views="+noOfViews+
			   ", categories= "+categories+
			   "}";
	}
	public int hashCode() {
		return Objects.hash(srno);
	}
	
}
