import java.util.ArrayList;

public class Playlist {
        private String name;
        private ArrayList<Song> songs;

        public Playlist(String name) {
            this.name = name;
            this.songs = new ArrayList<>();
        }

        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

    public ArrayList<Song> getSongs() {
        return songs;
    }

    public void addSong(Song song) {
            songs.add(song);
    }

    public void removeSong(Song song) {
            songs.remove(song);
    }

    public int getTotalDuration() {
            int total = 0;
            for (Song song : songs) {
                total += song.getDurationSec();
            }
            return total;
    }

    public void printSongs() {
            System.out.println("Playlist: " + name);
            for (int i = 0; i < songs.size(); i++) {
                System.out.println((i + 1) + "." + songs.get(i));
            }
    }

    public ArrayList<Song> filterByGenre(String genre) {
            ArrayList<Song> result = new ArrayList<>();
            for (Song song : songs) {
                if (song.getGenre().equals(genre)) {
                    result.add(song);
                }
            }
            return result;
    }

    public Song findByTitle(String title) {
            for (Song song : songs) {
                if (song.getTitle().equals(title)) {
                    return song;
                }
            }
            return null;
    }

    public void sortByDuration() {
           for (int i = 0; i < songs.size() - 1; i++) {
               for (int j = 0; j < songs.size() - 1 - i; j++) {
                   if (songs.get(j).getDurationSec() > songs.get(j + 1).getDurationSec()) {
                       Song temp = songs.get(j);
                       songs.set(j, songs.get(j + 1));
                       songs.set(j + 1, temp);
                   }
               }
           }
    }

    public void sortByTitle() {
            for (int i = 0; i < songs.size() - 1; i++) {
                for (int j = 0; j < songs.size() - 1 - i; j++) {
                    if (songs.get(j).getTitle().compareTo(songs.get(j + 1).getTitle()) > 0) {
                        Song temp = songs.get(j);
                        songs.set(j, songs.get(j + 1));
                        songs.set(j + 1, temp);
                    }
                }
            }
    }

    @Override
    public String toString() {
            return "Playlist{name='" + name + "', songs=" + songs.size()+ ", totalDuration=" + getTotalDuration() + " sec}";
    }
}
