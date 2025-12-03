package licznik;

public class LicznikModel {
    private int wartosc = 0;

    public int getWartosc() {
        return wartosc;
    }

    public void zwieksz() {
        wartosc++;
    }

    public void resetuj() {
        wartosc = 0;
    }
}