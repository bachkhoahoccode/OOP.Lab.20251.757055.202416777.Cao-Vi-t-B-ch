package hust.soict.dsai.aims.screen;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.cart.Cart;

public class CartScreenController {
    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, String> colMediaTitle;
    @FXML private TableColumn<Media, String> colMediacategory;
    @FXML private TableColumn<Media, Float> colMediaCost;
    @FXML private Button btnPlay, btnRemove;
    @FXML private Label lblTotal;

    private Cart cart; // set via constructor or after loader

    @FXML
    public void initialize() {
        // configure columns
        colMediaTitle.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("title"));
        colMediacategory.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("cost"));

        // initially hide
        btnPlay.setVisible(false);
        btnRemove.setVisible(false);

        tblMedia.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) updateButtonBar(newV);
            else { btnPlay.setVisible(false); btnRemove.setVisible(false); }
        });
    }

    public void setCart(Cart cart) {
        this.cart = cart;
        ObservableList<Media> obs = FXCollections.observableArrayList(cart.getItemsOrdered());
        tblMedia.setItems(obs);
        updateTotal();
    }

    private void updateButtonBar(Media m) {
        btnRemove.setVisible(true);
        btnPlay.setVisible(m instanceof hust.soict.dsai.aims.media.utilities.Playable);
    }

    @FXML
    private void removeMediaAction() {
        Media m = tblMedia.getSelectionModel().getSelectedItem();
        if (m != null) {
            cart.removeMedia(m);
            tblMedia.getItems().remove(m);
            updateTotal();
        }
    }

    @FXML
    private void playMediaAction() {
        Media m = tblMedia.getSelectionModel().getSelectedItem();
        if (m instanceof hust.soict.dsai.aims.media.utilities.Playable) {
            try {
                ((hust.soict.dsai.aims.media.utilities.Playable) m).play();
            } catch (Exception ex) {
                // show error dialog
                Alert a = new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK);
                a.showAndWait();
            }
        }
    }

    private void updateTotal() {
        double total = tblMedia.getItems().stream().mapToDouble(Media::getCost).sum();
        lblTotal.setText(String.format("%.2f $", total));
    }
}
