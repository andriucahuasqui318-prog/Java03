package vic.infraestructura;

import vic.dominio.Videojuego;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoRepositorioDB implements VideojuegoRepositorio {
    private String database;
    private String user;
    private String password;
    private String sqlConsulta = "select id, nombre, plataforma, precio from videojuego;";

    public VideojuegoRepositorioDB(String database, String user, String password) {
        this.database = database;
        this.user = user;
        this.password = password;
    }

    @Override
    public List<Videojuego> getAll() throws Exception {
        List<Videojuego> lista = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(this.sqlConsulta);

            while (res.next()) {
                Videojuego juego = new Videojuego(
                    res.getInt("id"),
                    res.getString("nombre"),
                    res.getString("plataforma"),
                    res.getDouble("precio")
                );
                lista.add(juego);
            }
            conn.close();
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar la base de datos: " + e.getMessage(), e);
        }
        return lista;
    }
}
