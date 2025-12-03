package Lista;

import java.sql.*;
import java.util.*;

public class ZadanieModel {
    private Connection conn;
    private final Integer listaId;

    public ZadanieModel() throws SQLException {
        this.listaId = null;
        conn = getConnection();
        createTable(conn);
    }

    public ZadanieModel(int listaId) throws SQLException {
        this.listaId = listaId;
        conn = getConnection();
    }

    private Connection getConnection() throws SQLException {

        return DriverManager.getConnection("jdbc:mysql://localhost:3306/4tf_todolista", "root", "");
    }

    private void createTable(Connection c) throws SQLException {
        Statement stmt = c.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS zadania (id INT PRIMARY KEY AUTO_INCREMENT,tresc TEXT,status TEXT,lista_id INT, INDEX(lista_id))");
    }

    public void usunWszystkieZadaniaZListy() throws SQLException {
        if (this.listaId == null) return;
        PreparedStatement ps = conn.prepareStatement("DELETE FROM zadania WHERE lista_id=?");
        ps.setInt(1, this.listaId);
        ps.executeUpdate();
    }

    public List<Integer> pobierzIstniejaceIDList() throws SQLException {
        List<Integer> listaId = new ArrayList<>();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT DISTINCT lista_id FROM zadania ORDER BY lista_id");
        while (rs.next()) {
            listaId.add(rs.getInt("lista_id"));
        }
        return listaId;
    }

    public int pobierzMaksymalneIDList() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT MAX(lista_id) FROM zadania");
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }


    public void dodajZadanie(String tresc, String status) throws SQLException {
        if (this.listaId == null) throw new SQLException("Błąd: Model nie zainicjowany z ID listy.");
        PreparedStatement ps = conn.prepareStatement("INSERT INTO zadania (tresc, status, lista_id) VALUES (?, ?, ?)");
        ps.setString(1, tresc);
        ps.setString(2, status);
        ps.setInt(3, this.listaId);
        ps.executeUpdate();
    }

    public void usunZadanie(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM zadania WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public List<String> pobierzWszystkieZadania() throws SQLException {
        if (this.listaId == null) return Collections.emptyList();

        List<String> lista = new ArrayList<>();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT id, tresc, status FROM zadania WHERE lista_id=" + this.listaId + " ORDER BY id DESC");
        while (rs.next()) {
            lista.add(rs.getInt("id") + ": " + rs.getString("tresc") + " [" + rs.getString("status") + "]");
        }
        return lista;
    }
}