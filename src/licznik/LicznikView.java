package licznik;

import javax.swing.*;
import java.awt.event.ActionListener;

public class LicznikView extends JFrame {
    private JLabel licznikLabel = new JLabel("Licznik: 0");
    private JButton zwiekszButton = new JButton("Zwiększ");
    private JButton resetButton = new JButton("Resetuj");

    public LicznikView() {
        super("Licznik MVC");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(300, 150);

        JPanel panel = new JPanel();
        panel.add(licznikLabel);
        panel.add(zwiekszButton);
        panel.add(resetButton);
        this.add(panel);
    }

    public void setLicznikWartosc(int nowaWartosc) {
        licznikLabel.setText("Licznik: " + nowaWartosc);
    }

    public void addZwiekszListener(ActionListener listenForZwiekszButton) {
        zwiekszButton.addActionListener(listenForZwiekszButton);
    }

    public void addResetListener(ActionListener listenForResetButton) {
        resetButton.addActionListener(listenForResetButton);
    }
}