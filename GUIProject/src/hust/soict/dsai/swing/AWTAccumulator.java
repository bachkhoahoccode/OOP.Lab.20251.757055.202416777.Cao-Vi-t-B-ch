package hust.soict.dsai.swing;

import java.awt.*;
import java.awt.event.*;

public class AWTAccumulator extends Frame {
    private TextField tfInput, tfOutput;
    private int sum = 0;

    public AWTAccumulator() {
        setLayout(new GridLayout(2, 2));

        add(new Label("Enter an integer:"));
        tfInput = new TextField(10);
        tfInput.addActionListener(new TFListener());
        add(tfInput);

        add(new Label("Sum:"));
        tfOutput = new TextField("0", 10);
        tfOutput.setEditable(false);
        add(tfOutput);

        setTitle("AWT Accumulator");
        setSize(300, 100);
        setVisible(true);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){ dispose(); }
        });
    }

    private class TFListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                int num = Integer.parseInt(tfInput.getText().trim());
                sum += num;
                tfOutput.setText(String.valueOf(sum));
                tfInput.setText("");
            } catch (NumberFormatException ex) {
                tfInput.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new AWTAccumulator();
    }
}
