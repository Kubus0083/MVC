package Lista;

import javax.swing.SwingUtilities;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class Main {
    private static AtomicInteger listIdCounter;
    private static ZadanieView view;
    private static List<TaskContext> listyTasks = new ArrayList<>();

    static class TaskContext {
        ZadanieModel model;
        ZadaniePanel panel;
        ZadanieController controller;

        public TaskContext(ZadanieModel model, ZadaniePanel panel, ZadanieController controller) {
            this.model = model;
            this.panel = panel;
            this.controller = controller;
        }
    }

    public static void main() {
        SwingUtilities.invokeLater(() -> {
            try {
                view = new ZadanieView();

                ZadanieModel startupModel = new ZadanieModel();

                int maxId = startupModel.pobierzMaksymalneIDList();
                listIdCounter = new AtomicInteger(maxId);

                List<Integer> existingIds = startupModel.pobierzIstniejaceIDList();

                for (int listId : existingIds) {
                    dodajKontekstListy(listId);
                }

                view.getDodajListeButton().addActionListener(e -> dodajNowaListe());

            } catch (Exception e) {
                System.err.println("Błąd inicjalizacji aplikacji. Sprawdź połączenie z MySQL i bazę danych 'zadania_db'.");
                e.printStackTrace();
            }
        });
    }

    private static void usunKontekstListy(ZadaniePanel panelDoUsuniecia) {
        view.usunListe(panelDoUsuniecia);
        listyTasks.removeIf(context -> context.panel == panelDoUsuniecia);
    }

    private static void dodajKontekstListy(int listId) throws SQLException {
        String cardName = "Lista zadań " + listId;

        Consumer<ZadaniePanel> removalCallback = Main::usunKontekstListy;

        ZadanieModel model = new ZadanieModel(listId);
        ZadaniePanel panel = view.dodajNowaListe(cardName);

        ZadanieController controller = new ZadanieController(model, panel, removalCallback);
        panel.setLista(model.pobierzWszystkieZadania());

        listyTasks.add(new TaskContext(model, panel, controller));
    }

    public static void dodajNowaListe() {
        int currentListId = listIdCounter.incrementAndGet();
        try {
            dodajKontekstListy(currentListId);
        } catch (SQLException ex) {
            System.err.println("Błąd podczas tworzenia nowej listy.");
            ex.printStackTrace();
        }
    }
}