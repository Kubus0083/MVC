package Lista;

import javax.swing.*;
import java.awt.*;

public class ZadanieView extends JFrame {
    private JTabbedPane tabbedPane;
    private JButton dodajListeButton;

    public ZadanieView() {
        tabbedPane = new JTabbedPane();
        dodajListeButton = new JButton("Dodaj nową listę");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(dodajListeButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        this.setContentPane(mainPanel);
        this.setTitle("Menadżer Zadań (MySQL)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 400);
        this.setVisible(true);
    }

    public ZadaniePanel dodajNowaListe(String nazwaKarty) {
        ZadaniePanel panel = new ZadaniePanel();
        tabbedPane.addTab(nazwaKarty, panel);
        tabbedPane.setSelectedComponent(panel);
        this.repaint();
        return panel;
    }
    public void usunListe(ZadaniePanel panel) {
        tabbedPane.remove(panel);
    }

    public JButton getDodajListeButton() {
        return dodajListeButton;
    }
}