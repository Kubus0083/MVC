//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import licznik.LicznikController;
import licznik.LicznikModel;
import licznik.LicznikView;

import javax.swing.SwingUtilities;


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            LicznikModel model = new LicznikModel();

            LicznikView view = new LicznikView();

            LicznikController controller = new LicznikController(model, view);

            view.setVisible(true);
        });
    }