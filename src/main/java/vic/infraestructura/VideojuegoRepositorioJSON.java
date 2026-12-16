package vic.infraestructura;

import vic.dominio.Videojuego;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;

public class VideojuegoRepositorioJSON implements VideojuegoRepositorio {
    private String nombreArchivo;

    public VideojuegoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Videojuego> getAll() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        File archivoJson = new File(nombreArchivo);
        return mapper.readValue(archivoJson, new TypeReference<List<Videojuego>>() {});
    }
}
