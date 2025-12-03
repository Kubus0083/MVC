package KwadaraL;

public class Main {
    public static void main(String[] args) {
        KwadratModel model = new KwadratModel();
        KwadratView view = new KwadratView();
        new KwadratController(model, view);
    }
}
