package hust.soict.dsai.aims.store;
import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
    private static ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public static ArrayList<Media> getItemsInStore(){
        return itemsInStore;
    }
    public void addMedia(Media media) {
        itemsInStore.add(media);
        System.out.println("The disc has been added");
    }
    public void removeMedia(Media media) {
        if( itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("The disc has been removed");
        } else {
            System.out.println("The disc is not found");
        }
    }
    
    public static String printStore(){
        String result = "***********************STORE***********************\n";
        for (int i = 0; i < itemsInStore.size(); i++) {
            result += (i + 1) + ". " + itemsInStore.get(i).toString() + "\n";
        }
        result += "*************************************************";
        return result;
    }

    public void searchByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.isMatch(title)) {
                System.out.println("Found DVD: " + media.toString());
                return;
            }
        }
        System.out.println("No DVD found with the title: " + title);
    }
    public void searchById(int id) {
        for (Media media : itemsInStore) {
            if (media.getId() == id) {
                System.out.println("Found DVD: " + media.toString());
                return;
            }
        }
        System.out.println("No DVD found with the id: " + id);
    }
    
}