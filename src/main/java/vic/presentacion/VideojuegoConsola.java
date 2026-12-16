package vic.presentacion;

import vic.dominio.Videojuego;
import java.util.List;

public class VideojuegoConsola implements VideojuegoSalida {

    @Override
    public void show(List<Videojuego> lista) throws Exception {
        System.out.println("=== LISTA DE VIDEOJUEGOS ===");
        for (Videojuego juego : lista) {
            System.out.println(juego);
        }
    }
}
