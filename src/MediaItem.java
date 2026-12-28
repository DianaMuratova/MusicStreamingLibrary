public abstract class MediaItem {
    private String title;
    private int durationSec;

    public MediaItem(String title, int durationSec) {
        this.title = title;
        this.durationSec = durationSec;
    }

    public String getTitle() {
        return title;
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

    public String getFormattedDuration() {
        int min = durationSec / 60;
        int sec = durationSec % 60;
        return String.format("%d:%02d", min, sec);
    }

    public abstract String getInfo();
}
