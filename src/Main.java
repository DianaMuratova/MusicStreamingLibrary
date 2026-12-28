import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("The Weeknd", "Canada", 119_100_000);
        Artist artist2 = new Artist("Lana Del Rey", "USA", 73900000);
        Artist artist3 = new Artist("Harry Styles", "UK", 64800000);

        Song song1 = new Song("Blinding Lights", artist1, 200, "Synth-Pop");
        Song song2 = new Song("Starboy", artist1, 230, "Electropop");
        Song song3 = new Song("Summertime Sadness", artist2, 264, "Indie Pop");
        Song song4 = new Song("Young and Beautiful", artist2, 236, "Baroque Pop");
        Song song5 = new Song("As It Was", artist3, 167, "Synth-Pop");
        Song song6 = new Song("Watermelon Sugar", artist3, 173, "Pop Rock");

        Song songCopy = new Song("Blinding Lights", artist1, 200, "Synth-Pop");

        Playlist playlist = new Playlist("My Favorites");
        playlist.addSong(song1);
        playlist.addSong(song2);
        playlist.addSong(song3);
        playlist.addSong(song4);
        playlist.addSong(song5);
        playlist.addSong(song6);

        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(artist3);
        System.out.println();
        playlist.printSongs();
        System.out.println(playlist);

        System.out.println();
        System.out.println("song3 longer than song1: " + song3.isLongerThan(song1));
        System.out.println("artist1 has more listeners: " + (artist1.getMonthlyListeners() > artist2.getMonthlyListeners()));
        System.out.println("song1 == songCopy: " + (song1 == songCopy));
        System.out.println("same title: " + song1.getTitle().equals(songCopy.getTitle()));

        System.out.println("song1.equals(songCopy): " + song1.equals(songCopy));

        System.out.println();
        System.out.println("Lana Del Rey popular: " + artist2.isPopular());
        artist2.setMonthlyListeners(500000);
        System.out.println("Lana Del Rey popular after update: " + artist2.isPopular());

        System.out.println("Before: " + song1.getTitle());
        song1.setTitle("Save your tears");
        System.out.println("After: " + song1.getTitle());

        Podcast podcast1 = new Podcast("Tech Talk", 1800, "Alex", 12);

        ArrayList<MediaItem> library = new ArrayList<>();
        library.add(song1);
        library.add(song3);
        library.add(podcast1);

        System.out.println();
        System.out.println("---Library---");
        for (MediaItem item : library) {
            System.out.println(item.getInfo());
        }

        System.out.println();
        System.out.println("--- Filter: Synth-Pop ---");
        for (Song s : playlist.filterByGenre("Synth-Pop")) {
            System.out.println(s);
        }

        System.out.println();
        System.out.println("--- Search: Starboy ---");
        System.out.println(playlist.findByTitle("Starboy"));

        System.out.println();
        System.out.println("--- Sorted by duration ---");
        playlist.sortByDuration();
        playlist.printSongs();

        System.out.println();
        System.out.println("--- Sorted by title ---");
        playlist.sortByTitle();
        playlist.printSongs();
    }
}