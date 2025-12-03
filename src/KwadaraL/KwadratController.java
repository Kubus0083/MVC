package KwadaraL;

import javax.swing.*;
import java.awt.event.*;

public class KwadratController {
    private KwadratModel model;
    private KwadratView view;

    public KwadratController(KwadratModel model, KwadratView view) {
        this.model = model;
        this.view = view;
        this.view.getObliczButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int liczba = Integer.parseInt(view.getInputText());
                    int wynik = model.obliczKwadrat(liczba);
                    view.setWynik(String.valueOf(wynik));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view, "Wprowadź poprawną liczbę całkowitą");
                }
            }
        });
    }
}
