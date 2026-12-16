package vic.infraestructura;

import vic.dominio.Videojuego;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoRepositorioTXT implements VideojuegoRepositorio {
    private String nombreArchivo;

    public VideojuegoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Videojuego> getAll() throws Exception {
        List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
        List<Videojuego> lista = new ArrayList<>();

        for (String fila : datos) {
            String[] campos = fila.split(";");
            int id = Integer.parseInt(campos[0]);
            String nombre = campos[1];
            String plataforma = campos[2];
            double precio = Double.parseDouble(campos[3]);

            Videojuego juego = new Videojuego(id, nombre, plataforma, precio);
            lista.add(juego);
        }
        return lista;
    }
}
