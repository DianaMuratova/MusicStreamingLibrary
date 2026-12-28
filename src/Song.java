import java.util.Objects;
public class Song extends MediaItem {
    private Artist artist;
    private String genre;

    public Song(String title, Artist artist, int durationSec, String genre) {
        super(title, durationSec);
        this.artist = artist;
        this.genre = genre;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public boolean isLongerThan(Song other) {
        return this.getDurationSec() > other.getDurationSec();
    }

    @Override
    public String getInfo() {
        return "Song: " + getTitle() + " by " + artist.getName() + " (" + genre + ") ";
    }
    @Override
    public String toString() {
        return "Song{title='" + getTitle()   + "', artist='" + artist.getName() + "', duration=" + getFormattedDuration() + ", genre='" + genre + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o ) return true;
        if (o == null  || getClass() != o.getClass()) return false;
        Song other = (Song) o;
        return getTitle().equals(other.getTitle()) && artist.getName().equals(other.artist.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle(), artist.getName());
    }
}
