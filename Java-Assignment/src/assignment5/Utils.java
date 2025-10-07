package assignment5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Calendar;

public class Utils {
	List<Song> songCollection;
	Utils(){
		songCollection = new ArrayList<Song>();
	}
	
	void updateSong(int serialNo, String newTitle, int newRating) {
	    for (Song song : songCollection) {
	        if (song.getSerialNo() == serialNo) {
	            song.setTitle(newTitle);
	            song.setRating(newRating);
	            System.out.println("\n✅ Song updated: " + song.getTitle());
	            return;
	        }
	    }
	    System.out.println("\n❌ Song with serial number " + serialNo + " not found.");
	}
	
	void addSong(Song song) {
		songCollection.add(song);
		System.out.println("✅ Song added: " + song.getTitle());
	}
	boolean removeSong(int serialNo) {
        for (int i = 0; i < songCollection.size(); i++) {
            if (songCollection.get(i).getSerialNo() == serialNo) {
            	System.out.println("\n✅ Song removed: " + songCollection.get(i));
                songCollection.remove(i);
                return true;
            }
        }
        return false;
    }
	void displayAllSongs() {
	    if (songCollection.isEmpty()) {
	        System.out.println("\nNo songs in the collection.");
	        return;
	    }
	    System.out.println("\n--- Song List ---");
	    for (Song song : songCollection) {
	        System.out.println(song);
	    }
	}
	void sortSongsByTitle() {
	    Collections.sort(songCollection, new Comparator<Song>() {
	        public int compare(Song s1, Song s2) {
	            return s1.getTitle().compareTo(s2.getTitle());
	        }
	    });
	    System.out.println("\n✅ Songs sorted by title.");
	}
	Song searchSongByTitle(String title) {
	    for (Song song : songCollection) {
	        if (song.getTitle().equalsIgnoreCase(title)) {
	            return song;
	        }
	    }
	    return null; // Return null if not found
	}
	List<Song> getSongsFromCurrentYear() {
	    List<Song> currentYearSongs = new ArrayList<>();
	    int currentYear = Calendar.getInstance().get(Calendar.YEAR);
	    for (Song song : songCollection) {
	        if (song.getRelease_year() == currentYear) {
	            currentYearSongs.add(song);
	        }
	    }
	    return currentYearSongs;
	}
	List<Song> getSongsByArtist(String artistName) {
	    List<Song> artistSongs = new ArrayList<>();
	    for (Song song : songCollection) {
	        if (song.getArtists().contains(artistName)) {
	            artistSongs.add(song);
	        }
	    }
	    return artistSongs;
	}
	void showTitleAndReleaseYear() {
	    System.out.println("\n--- Song Titles and Release Years ---");
	    for (Song song : songCollection) {
	        System.out.println("Title: " + song.getTitle() + ", Year: " + song.getRelease_year());
	    }
	}
	void displayHighestAndLowestRatedSongs() {
		System.out.println("\nDisplaying Highest and Lowest Rated Songs:");
	    if (songCollection.isEmpty()) {
	        System.out.println("No songs in the collection.");
	        return;
	    }

	    Song highestRated = Collections.max(songCollection, Comparator.comparingInt(Song::getRating));
	    Song lowestRated = Collections.min(songCollection, Comparator.comparingInt(Song::getRating));

	    System.out.println("🏆 Highest Rated Song: " + highestRated.getTitle() + " (Rating: " + highestRated.getRating() + ")");
	    System.out.println("👎 Lowest Rated Song: " + lowestRated.getTitle() + " (Rating: " + lowestRated.getRating() + ")");
	}
}
