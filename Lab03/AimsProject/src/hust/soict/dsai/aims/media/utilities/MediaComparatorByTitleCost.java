package hust.soict.dsai.aims.media.utilities;
import hust.soict.dsai.aims.media.Media;

public class MediaComparatorByTitleCost implements java.util.Comparator<Media> {
    @Override
    public int compare(Media media1, Media media2) {
        if (media1.getTitle().compareTo(media2.getTitle()) == 0) {
            return Float.compare(media1.getCost(), media2.getCost());
        } else {
            return media1.getTitle().compareTo(media2.getTitle());
        }
    }
}
