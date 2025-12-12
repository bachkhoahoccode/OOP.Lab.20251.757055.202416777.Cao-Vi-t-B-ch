package hust.soict.dsai.aims.media.disc;
import java.util.ArrayList;
import java.util.List;
import hust.soict.dsai.aims.media.utilities.Playable;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Track;

public class CompactDisc extends Disc implements Playable{
    private String artist;
    private List<Track> tracks = new ArrayList<Track>();

    public String getArtist() {
        return artist;
    }
    public CompactDisc() {
        // TODO: constructor stub
    }
    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("The track is already in the list");
        } else {
            tracks.add(track);
            System.out.println("The track has been added");
        }
    }
    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("The track has been removed");
        } else {
            System.out.println("The track is not in the list");
        }
    }
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }
    @Override
    public String toString() {
        return "CD - [" + getTitle() + "] - [" + getCategory() + "] : [" + getCost() + "] $";
    }
    @Override
    public void play() throws PlayerException{
        System.out.println("Playing CD: " + getTitle());
        for (Track track : tracks) {
            track.play();
        }
    }
}
