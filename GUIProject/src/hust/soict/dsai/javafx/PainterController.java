package hust.soict.dsai.javafx;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.event.ActionEvent;

public class PainterController {
    @FXML private Pane drawingAreaPane;
    @FXML private RadioButton rbPen, rbEraser;
    @FXML private ToggleGroup toolToggleGroup;

    private double brushSize = 6.0;

    @FXML
    private void drawingAreaMouseDragged(javafx.scene.input.MouseEvent event) {
        double x = event.getX();
        double y = event.getY();
        Circle dot = new Circle(x, y, brushSize / 2.0);

        if (rbEraser.isSelected()) {
            dot.setStyle("-fx-fill: white;"); // eraser: white circle
        } else {
            dot.setStyle("-fx-fill: black;");
        }
        drawingAreaPane.getChildren().add(dot);
    }

    @FXML
    private void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}
