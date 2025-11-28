package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;
public class Cart{
    public static final int MAX_NUMBERS_ORDERED = 20;
    private static ArrayList<Media> itemsOrdered = new ArrayList<Media>();
    
    public static ArrayList<Media> getItemsOrdered(){
        return itemsOrdered;
    }
    @Override
    public void addMedia(Media media) {
        if (itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
            itemsOrdered.add(media);
            System.out.println("The disc has been added");
        } else {
            System.out.println("The cart is almost full");
        }
    }
    public void addMedia(ArrayList<Media> mediaList) {
        for (Media media : mediaList) {
            if (itemsOrdered.size() < MAX_NUMBERS_ORDERED) {
                itemsOrdered.add(media);
                System.out.println("The disc has been added");
            } else {
                System.out.println("The cart is almost full");
                break;
            }
        }
    }
    @Override
    public void removeMedia(Media media) {
        if( itemsOrdered.contains(media)) {
            itemsOrdered.remove(media);
            System.out.println("The disc has been removed");
        } else {
            System.out.println("The disc is not found");
        }
    }
    public void removeMedia(ArrayList<Media> mediaList) {
        for (Media media : mediaList) {
            if( itemsOrdered.contains(media)) {
                itemsOrdered.remove(media);
                System.out.println("The disc " +media.getTitle()+ " has been removed");
            } else {
                System.out.println("The disc " +media.getTitle()+ " is not found");
            }
        }
    }
    public void emptyCart(){
        Cart.itemsOrdered.clear();
    }
    public String printCart() {
        String result = "***********************CART***********************\n";
        for (int i = 0; i < itemsOrdered.size(); i++) {
            result += (i + 1) + ". " + itemsOrdered.get(i).toString() + "\n";
        }
        result += "Total cost: [" + totalCost() + "] $\n";
        result += "*************************************************";
        return result;
    }
    @Override
    public void searchByTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.isMatch(title)) {
                System.out.println("Found DVD: " + media.toString());
            }
        }
        System.out.println("No DVD found with the title: " + title);
    }
    @Override
    public void searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Found DVD: " + media.toString());
            }
        }
        System.out.println("No DVD found with the id: " + id);
    }
    
    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }
}

