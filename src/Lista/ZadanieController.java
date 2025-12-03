package Lista;

import javax.swing.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.function.Consumer; // Nowy import

public class ZadanieController {
    private ZadanieModel model;
    private ZadaniePanel panel;
    private Consumer<ZadaniePanel> removalCallback;

    public ZadanieController(ZadanieModel model, ZadaniePanel panel, Consumer<ZadaniePanel> removalCallback) {
        this.model = model;
        this.panel = panel;
        this.removalCallback = removalCallback;

        this.panel.getDodajButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String trescZadania = panel.getTresc().trim();
                if (trescZadania.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "Treść zadania nie może być pusta!", "Błąd walidacji", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                try {
                    model.dodajZadanie(trescZadania, "Nowe");
                    panel.setLista(model.pobierzWszystkieZadania());
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(panel, "Błąd dodawania zadania: " + ex.getMessage());
                }
            }
        });

        this.panel.getUsunButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String selected = panel.getListaZadan().getSelectedValue();

                    if (selected != null) {
                        int id = Integer.parseInt(selected.split(":")[0].trim());
                        model.usunZadanie(id);
                        panel.setLista(model.pobierzWszystkieZadania());
                    } else {

                        int confirm = JOptionPane.showConfirmDialog(panel, "Czy na pewno chcesz usunąć całą listę zadań? Spowoduje to usunięcie wszystkich zadań z tej karty z bazy danych.", "Potwierdź usunięcie listy", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                        if (confirm == JOptionPane.YES_OPTION) {
                            model.usunWszystkieZadaniaZListy();
                            removalCallback.accept(panel);
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "Błąd parsowania ID zadania.", "Błąd", JOptionPane.ERROR_MESSAGE);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(panel, "Błąd operacji usuwania: " + ex.getMessage());
                }
            }
        });
    }
}