package vic.infraestructura;

import vic.dominio.Videojuego;
import java.util.List;

public interface VideojuegoRepositorio {
    List<Videojuego> getAll() throws Exception;

    default boolean grabar(Videojuego videojuego) throws Exception {
        throw new UnsupportedOperationException("Grabar no soportado en este repositorio");
    }
}
