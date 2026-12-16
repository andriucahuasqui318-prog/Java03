package vic.presentacion;

import vic.dominio.Videojuego;
import java.util.List;

public interface VideojuegoSalida {
    void show(List<Videojuego> lista) throws Exception;
}
