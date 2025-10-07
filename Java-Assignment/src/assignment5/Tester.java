package assignment5;

import java.util.HashSet;
import java.util.List;

public class Tester {

    public static void main(String[] args) {

        // 1. Create an instance of the Utils class
        Utils songManager = new Utils();

        // 2. Create some Song objects and add them to the collection
        System.out.println();
        HashSet<String> artists1 = new HashSet<>();
        artists1.add("Ed Sheeran");
        artists1.add("Justin Bieber");
        Song song1 = new Song("I Don't Care", artists1, 2019, 4);
        song1.setSerialNo(1);
        songManager.addSong(song1);

        HashSet<String> artists2 = new HashSet<>();
        artists2.add("Dua Lipa");
        Song song2 = new Song("Levitating", artists2, 2020, 5);
        song2.setSerialNo(2);
        songManager.addSong(song2);

        HashSet<String> artists3 = new HashSet<>();
        artists3.add("The Weeknd");
        Song song3 = new Song("Blinding Lights", artists3, 2020, 5);
        song3.setSerialNo(3);
        songManager.addSong(song3);
        
        // 3. Display all songs to see the initial state
        songManager.displayAllSongs();

        // 4. Update a song's rating
        // Hint: Pass the serial number and the new values to the update method
        songManager.updateSong(1, "I Don't Care", 3);
        songManager.displayAllSongs();

        // 5. Remove a song
        // Hint: Pass the serial number of the song to be removed
        songManager.removeSong(3);

        // 6. Display all songs again to see the changes
        songManager.displayAllSongs();

        // 7. Sort the songs by title and display the sorted list
        songManager.sortSongsByTitle();
        songManager.displayAllSongs();

        // 8. Search for a song by title and display it
        // Hint: The method returns a Song object, check if it's not null before printing
        Song foundSong = songManager.searchSongByTitle("Levitating");
        if (foundSong != null) {
            System.out.println("\n✅ Found song: " + foundSong.getTitle()+" at index: "+foundSong.getSerialNo());
        }

        // 9. Get and display songs released in the current year
        // Hint: This will depend on the current year. Since the songs are from 2020 and 2019, this list will be empty
        // Add a new song with the current year to test this feature
        List<Song> currentYearSongs = songManager.getSongsFromCurrentYear();
        System.out.println("\n--- Songs from Current Year ---");
        for (Song song : currentYearSongs) {
            System.out.println(song.getTitle());
        }

        // 10. Get and display songs by a specific artist
        // Hint: Pass the artist's name as a string
        List<Song> edSheeranSongs = songManager.getSongsByArtist("Ed Sheeran");
        System.out.println("\n--- Songs by Ed Sheeran ---");
        for (Song song : edSheeranSongs) {
            System.out.println(song.getTitle());
        }
        
        // 11. Display song titles and release years
        songManager.showTitleAndReleaseYear();

        // 12. Display the highest and lowest rated songs
        songManager.displayHighestAndLowestRatedSongs();
    }
}