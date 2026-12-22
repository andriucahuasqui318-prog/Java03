package vic.infraestructura;

import vic.dominio.Videojuego;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoRepositorioDB implements VideojuegoRepositorio {
    private String database;
    private String user;
    private String password;

    private String sqlConsulta = "select id, nombre, plataforma, precio from videojuego;";
    private String sqlConsultaPorId = "select 1 from videojuego where id = ?;";
    private String sqlInsert = "insert into videojuego (id, nombre, plataforma, precio) values (?, ?, ?, ?);";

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

    public boolean existe(int id) {
        try (Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
             PreparedStatement stm = conn.prepareStatement(this.sqlConsultaPorId)) {
            stm.setInt(1, id);
            try (ResultSet res = stm.executeQuery()) {
                return res.next();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al verificar si existe el videojuego: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean grabar(Videojuego videojuego) {
        if (existe(videojuego.getId())) {
            throw new RuntimeException("El ID del videojuego ya existe en la base de datos");
        }
        try (Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
             PreparedStatement stm = conn.prepareStatement(this.sqlInsert)) {
            stm.setInt(1, videojuego.getId());
            stm.setString(2, videojuego.getNombre());
            stm.setString(3, videojuego.getPlataforma());
            stm.setDouble(4, videojuego.getPrecio());
            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al grabar el nuevo videojuego: " + e.getMessage(), e);
        }
    }
}

