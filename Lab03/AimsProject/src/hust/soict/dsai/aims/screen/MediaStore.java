package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.*;
import hust.soict.dsai.aims.cart.*;
import hust.soict.dsai.aims.media.utilities.Playable;

import javax.naming.LimitExceededException;
import javax.swing.*;
import java.awt.*;

public class MediaStore extends JPanel {
    private Media media;
    private Store store;
    private Cart cart;

    public MediaStore(Media m) {
        this.media = m;
        setLayout(new BorderLayout());
        JLabel title = new JLabel("<html><center>" + m.getTitle() + "</center></html>", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        JButton btnAddToCart = new JButton("Add to cart");
        btnAddToCart.addActionListener(e -> {
            System.out.println("Add to cart: " + media.getTitle());
            store.addMedia(media);
            try {
                cart.addMedia(media);
            } catch (LimitExceededException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
        });

        JPanel bottom = new JPanel(new FlowLayout());
        bottom.add(btnAddToCart);

        if (media instanceof Playable) {
            JButton btnPlay = new JButton("Play");
            btnPlay.addActionListener(e -> {
                try {
                    ((Playable) media).play();
                } catch (Exception ex) {
                    // show dialog
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Play Error", JOptionPane.ERROR_MESSAGE);
                }
            });
            bottom.add(btnPlay);
        }

        add(bottom, BorderLayout.SOUTH);
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
    }
}
