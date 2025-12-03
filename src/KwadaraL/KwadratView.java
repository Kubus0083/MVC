package KwadaraL;

import javax.swing.*;

public class KwadratView extends JFrame {
    private JTextField inputField;
    private JLabel wynikLabel;
    private JButton obliczButton;

    public KwadratView() {
        inputField = new JTextField(10);
        wynikLabel = new JLabel("Wynik: ");
        obliczButton = new JButton("Oblicz");

        JPanel panel = new JPanel();
        panel.add(inputField);
        panel.add(obliczButton);
        panel.add(wynikLabel);

        this.setContentPane(panel);
        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public String getInputText() {
        return inputField.getText();
    }

    public void setWynik(String wynik) {
        wynikLabel.setText("Wynik: " + wynik);
    }

    public JButton getObliczButton() {
        return obliczButton;
    }
}
