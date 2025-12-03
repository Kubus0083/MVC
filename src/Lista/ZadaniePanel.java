package Lista;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ZadaniePanel extends JPanel {
    private JList<String> listaZadan;
    private DefaultListModel<String> modelListy;
    private JTextField poleTresc;
    private JButton dodajButton;
    private JButton usunButton;

    public ZadaniePanel() {
        modelListy = new DefaultListModel<>();
        listaZadan = new JList<>(modelListy);
        poleTresc = new JTextField(15);
        dodajButton = new JButton("Dodaj");
        usunButton = new JButton("Usuń");

        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.add(poleTresc);
        inputPanel.add(dodajButton);
        inputPanel.add(usunButton);

        add(new JScrollPane(listaZadan), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
    }

    public String getTresc() {
        return poleTresc.getText();
    }

    public JButton getDodajButton() {
        return dodajButton;
    }

    public JButton getUsunButton() {
        return usunButton;
    }

    public JList<String> getListaZadan() {
        return listaZadan;
    }

    public void setLista(List<String> zadania) {
        modelListy.clear();
        for (String z : zadania) {
            modelListy.addElement(z);
        }
        poleTresc.setText("");
    }
}