package hust.soict.dsai.aims;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.disc.*;
import hust.soict.dsai.aims.store.Store;
import java.util.Scanner;

import javax.naming.LimitExceededException;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.media.utilities.Playable;

public class Aims {
    public static Store store;
    public static Cart cart;
    public static void main(String[] args) throws Exception {

        store = new Store();
        cart = new Cart();
        Scanner scanner = new Scanner(System.in);
        int menuchoice;
        do {
            showMenu();
            menuchoice = scanner.nextInt();
            switch (menuchoice) {
                case 1 -> storeHandler(scanner, store, cart);
                case 2 -> updateStoreOptions(store, scanner);
                case 3 -> cartHandler(cart, scanner);
                case 0 -> {
                    System.out.println("Exiting the program...");
                    return;
                    }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2-3");
            }
        }while (menuchoice != 0);
        scanner.close();        
    }
    private static void showMenu() {
            System.out.println("AIMS: ");
            System.out.println("--------------------------------");
            System.out.println("1. View store");
            System.out.println("2. Update store");
            System.out.println("3. See current cart");
            System.out.println("0. Exit");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2-3");
    }
    private static void storeMenu() {
        System.out.println("Store Menu: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to Cart");
        System.out.println("3. Play a media");
        System.out.println("4. see current Cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }
    private static void storeHandler(Scanner scanner, Store store, Cart cart) throws PlayerException {
        int storechoice;
        while (true){
            store.printStore();
            storeMenu();
            storechoice = scanner.nextInt();
            scanner.nextLine();
            switch (storechoice) {
                case 1 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null) media.toString();
                    mediaDetailHandler(scanner, cart);
                } 
                case 2 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null)
                        try {
                            cart.addMedia(media);
                        } catch (LimitExceededException e) {
                            e.printStackTrace();
                        }
                    System.out.println("The item has been added to Cart"); 
                }
                case 3 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null && media instanceof Playable) ((Playable)media).play();
                    else System.out.println("The item cannot be played");
                }
                case 4 -> cartHandler(cart, scanner);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2-3-4");
            }
        }
    }
    private static void updateStoreOptions(Store store, Scanner scanner){
        int updatechoice;
        while (true){
            System.out.println("Update Store: ");
            System.out.println("--------------------------------");
            System.out.println("1. Remove a media from Store");
            System.out.println("2. Add a media to Store");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2-3");
            updatechoice = scanner.nextInt();
            scanner.nextLine();
            switch (updatechoice) {
                case 1 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null) store.removeMedia(media);
                    System.out.println("The item has been removed"); 
                }
                case 2 -> addNewMedia(store, scanner);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2");
            }
        }
    }

    private static void mediaDetailsMenu() {
            System.out.println("Media Details Menu: ");
            System.out.println("--------------------------------");
            System.out.println("1. Add to cart");
            System.out.println("2. Play");
            System.out.println("0. Back");
            System.out.println("--------------------------------");
            System.out.println("Please choose a number: 0-1-2");
    }
    private static void mediaDetailHandler(Scanner scanner, Cart cart){
        int mediachoice;
        while (true){
            mediaDetailsMenu();
            mediachoice = scanner.nextInt();
            switch (mediachoice) {
                case 1 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null)
                        try {
                            cart.addMedia(media);
                        } catch (LimitExceededException e) {
                            e.printStackTrace();
                        }
                    System.out.println("The item has been added to Cart");
                } 
                case 2 -> {
                    Media media = mediaValidator(scanner, "STORE");
                    if (media != null && media instanceof Playable)
                        try {
                            ((Playable)media).play();
                        } catch (PlayerException e) {
                            e.printStackTrace();
                        }
                    else System.out.println("The item cannot be played");
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2");
            }
        }
    }

    private static void cartMenu() {
        System.out.println("Cart Menu: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }
    private static void cartHandler(Cart cart, Scanner scanner) throws PlayerException{
        int cartchoice;
        while (true){
            cart.printCart();
            cartMenu();
            cartchoice = scanner.nextInt();
            switch (cartchoice) {
                case 1 -> filterHandler(scanner, cart);
                case 2 -> sortHandler(scanner, cart);
                case 3 -> {Media media = mediaValidator(scanner, "CART");
                    cart.removeMedia(media);
                    System.out.println("The item has been removed"); 
                }
                case 4 -> {
                    Media media = mediaValidator(scanner, "CART");
                    if (media != null && media instanceof Playable) ((Playable)media).play();
                    else System.out.println("The item cannot be played");
                }
                case 5 -> {System.out.println("The order has been placed");
                        cart.emptyCart();
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2-3-4");
            }
        }
    }
    private static Media mediaValidator(Scanner scanner, String type ){
        String title;
        while (true){
            System.out.println("Type the title of the media: ");
            title = scanner.nextLine().trim();
            if (type == "STORE"){
                for(Media media : store.getItemsInStore()){
                    if (media.isMatch(title)) return media;
                }
            }
            if (type == "CART"){
               for(Media media : cart.getItemsOrdered()){
                    if (media.isMatch(title)) return media;
                } 
            }
        }
    }
    private static void sortHandler(Scanner scanner, Cart cart){
        int sortchoice;
        while(true){
            System.out.println("Sorting Options: ");
            System.out.println("--------------");
            System.out.println("1. By title");
            System.out.println("2. By cost");
            System.out.println("0. Back");
            System.out.println("--------------");
            System.out.println("Please choose a number: 0-1-2");
            
            sortchoice = scanner.nextInt();
            switch(sortchoice){
                case 1 -> java.util.Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_TITLE_COST);
                case 2 -> java.util.Collections.sort(cart.getItemsOrdered(), Media.COMPARE_BY_COST_TITLE);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2-3-4");

            }
        }
    }
    private static void filterHandler(Scanner scanner, Cart cart){
        int sortchoice;
        String title;
        while(true){
            System.out.println("Filtering Options: ");
            System.out.println("--------------");
            System.out.println("1. By title");
            System.out.println("2. By id");
            System.out.println("0. Back");
            System.out.println("--------------");
            System.out.println("Please choose a number: 0-1-2");
            
            sortchoice = scanner.nextInt();
            scanner.nextLine();
            switch(sortchoice){
                case 1 -> {title = scanner.nextLine();
                    cart.searchByTitle(title);
                    }
                case 2 -> {int id = scanner.nextInt();
                    cart.searchById(id);
                    }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. PLease choose a number: 0-1-2-3-4");

            }
        }
    }
    private static void addNewMedia(Store store, Scanner scanner){
        System.out.println("Choose media type:");
        System.out.println("1. Book");
        System.out.println("2. DVD");
        System.out.println("3. CD");
        int type = scanner.nextInt();
        scanner.nextLine(); // flush newline

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.print("Enter cost: ");
        float cost = scanner.nextFloat();
        scanner.nextLine();
        Media media = null;

        switch (type) {
            case 1 -> media = new Book();
            case 2 -> media = new DigitalVideoDisc(title, category, cost);
            case 3 -> media = new CompactDisc();
            default -> {
                System.out.println("Invalid media type.");
                return;
            }
        }
        store.addMedia(media);
        System.out.println("The item has been added.");            
    }
}
