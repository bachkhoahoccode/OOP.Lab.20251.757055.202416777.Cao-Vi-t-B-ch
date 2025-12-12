package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.*;

 // Media, Store, Playable etc (your project)
import javax.swing.*;
import java.awt.*;

public class StoreScreen extends JFrame {
    private Store store;

    public StoreScreen(Store store) {
        this.store = store;
        setLayout(new BorderLayout());

        add(createNorth(), BorderLayout.NORTH);
        add(createCenter(), BorderLayout.CENTER);

        setTitle("AIMS - Store");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private JPanel createNorth() {
        JPanel north = new JPanel(new BorderLayout());
        north.add(createMenuBar(), BorderLayout.NORTH);
        north.add(createHeader(), BorderLayout.CENTER);
        return north;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuUpdateStore = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        JMenuItem addCD = new JMenuItem("Add CD");
        JMenuItem addDVD = new JMenuItem("Add DVD");
        menuUpdateStore.add(addBook);
        menuUpdateStore.add(addCD);
        menuUpdateStore.add(addDVD);

        JMenu menuViewStore = new JMenu("View");
        menuViewStore.add(new JMenuItem("View store"));

        menuBar.add(menuUpdateStore);
        menuBar.add(menuViewStore);
        return menuBar;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel title = new JLabel("AIMS");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        header.add(title);
        return header;
    }

    private JScrollPane createCenter() {
        JPanel center = new JPanel(new GridLayout(0, 3, 10, 10));
        for (Media m : store.getItemsInStore()) {
            center.add(new MediaStore(m));
        }
        JScrollPane sc = new JScrollPane(center);
        return sc;
    }

    public static void main(String[] args) {
        // Example: create a Store and open
        Store s = new Store(); 
        new StoreScreen(s);
    }
}
