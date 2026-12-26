public class Song {
    private String title;
    private Artist artist;
    private int durationSec;
    private String genre;

    public Song(String title, Artist artist, int durationSec, String genre) {
        this.title = title;
        this.artist = artist;
        this.durationSec = durationSec;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public int getDurationSec() {
        return durationSec;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDurationSec(int durationSec) {
        this.durationSec = durationSec;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getFormattedDuration() {
        int min = durationSec / 60;
        int sec = durationSec % 60;
        return String.format("%d:%02d", min, sec);
    }

    public boolean isLongerThan(Song other) {
        return this.durationSec > other.durationSec;
    }

    @Override
    public String toString() {
        return "Song{title='" + title + "', artist='" + artist.getName() + "', duration=" + getFormattedDuration() + ", genre='" + genre + "'}";
    }
}
