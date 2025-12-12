package hust.soict.dsai.aims.media;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.utilities.Playable;

public class Track implements Playable{
    String title;
    int length;
    public String getTitle() {
        return title;
    }
    public int getLength() {
        return length;
    }
    public Track(String title, int length) {
        this.title = title;
        this.length = length;
    }
    @Override
    public boolean equals (Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Track other = (Track) obj;
        return title.equalsIgnoreCase(other.title) && length == other.length;
    }
    @Override
    public void play() throws PlayerException{
        System.out.println("Playing track: " + getTitle());
        System.out.println("Track length: " + getLength());
    }
}
