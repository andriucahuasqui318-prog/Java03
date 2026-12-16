package vic.infraestructura;

import vic.dominio.Videojuego;
import java.util.List;

public interface VideojuegoRepositorio {
    List<Videojuego> getAll() throws Exception;
}
