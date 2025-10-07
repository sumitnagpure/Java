package assignment5;

import java.util.HashSet;

public class Song {
	int serialNo;
	String title;
	HashSet<String> artists;
	int release_year;
	int rating;
	
	Song(String title, HashSet<String> artists, int release_year, int rating){
		this.title=title;
		this.artists=artists;
		this.release_year=release_year;
		this.rating=rating;
	}
	
	public int getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(int serialno) {
		this.serialNo = serialno;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public HashSet<String> getArtists() {
		return artists;
	}
	public void setArtists(HashSet<String> artists) {
		this.artists = artists;
	}
	public int getRelease_year() {
		return release_year;
	}
	public void setRelease_year(int release_year) {
		this.release_year = release_year;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	public String toString() {
	    return "Song [Serial No: " + serialNo + 
	           ", Title: " + title + 
	           ", Artists: " + artists + 
	           ", Release Year: " + release_year + 
	           ", Rating: " + rating + "]";
	}
}
