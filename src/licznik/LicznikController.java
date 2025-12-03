package licznik;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LicznikController {
    private LicznikModel model;
    private LicznikView view;

    public LicznikController(LicznikModel model, LicznikView view) {
        this.model = model;
        this.view = view;

        this.view.addZwiekszListener(new ZwiekszListener());
        this.view.addResetListener(new ResetListener());
    }

    class ZwiekszListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            model.zwieksz();

            view.setLicznikWartosc(model.getWartosc());
        }
    }

    class ResetListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.resetuj();
            view.setLicznikWartosc(model.getWartosc());
        }
    }
}