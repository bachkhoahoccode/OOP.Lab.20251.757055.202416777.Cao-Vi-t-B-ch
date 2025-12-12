package hust.soict.dsai.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NumberGrid extends JFrame {
    private JButton[] btnNumbers = new JButton[10];
    private JButton btnDelete, btnReset;
    private JTextField tfDisplay;

    public NumberGrid() {
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        tfDisplay = new JTextField();
        tfDisplay.setEditable(false);
        cp.add(tfDisplay, BorderLayout.NORTH);

        JPanel panelButtons = new JPanel(new GridLayout(4, 3, 5, 5));
        addButtons(panelButtons);
        cp.add(panelButtons, BorderLayout.CENTER);

        setTitle("Number Grid");
        setSize(250, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void addButtons(JPanel panel) {
        ButtonListener listener = new ButtonListener();
        for (int i = 1; i <= 9; i++) {
            btnNumbers[i] = new JButton(String.valueOf(i));
            btnNumbers[i].addActionListener(listener);
            panel.add(btnNumbers[i]);
        }
        btnDelete = new JButton("DEL");
        btnDelete.addActionListener(listener);
        panel.add(btnDelete);

        btnNumbers[0] = new JButton("0");
        btnNumbers[0].addActionListener(listener);
        panel.add(btnNumbers[0]);

        btnReset = new JButton("C");
        btnReset.addActionListener(listener);
        panel.add(btnReset);
    }

    private class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();
            // Digit buttons
            for (int i = 0; i <= 9; i++) {
                if (src == btnNumbers[i]) {
                    tfDisplay.setText(tfDisplay.getText() + i);
                    return;
                }
            }
            // DEL: delete last char
            if (src == btnDelete) {
                String s = tfDisplay.getText();
                if (!s.isEmpty()) {
                    tfDisplay.setText(s.substring(0, s.length() - 1));
                }
                return;
            }
            // C: reset
            if (src == btnReset) {
                tfDisplay.setText("");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumberGrid());
    }
}
