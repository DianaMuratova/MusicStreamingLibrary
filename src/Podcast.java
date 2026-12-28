public class Podcast extends MediaItem {
    private String host;
    private int episodeNumber;

    public Podcast(String title, int durationSec, String host, int episodeNumber) {
        super(title, durationSec);
        this.host = host;
        this.episodeNumber = episodeNumber;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getEpisodeNumber() {
        return episodeNumber;
    }

    @Override
    public String getInfo() {
        return "Podcast: " + getTitle() + ", episode " + episodeNumber + ", host: " + host;
    }

    @Override
    public String toString() {
        return "Podcast{title='" + getTitle() + "', host='" + host + "', episode=" + episodeNumber + ", duration=" + getFormattedDuration() + "}";
    }
}
