package vic;

import vic.dominio.Configuracion;
import vic.dominio.Videojuego;
import vic.infraestructura.VideojuegoRepositorio;
import vic.aplicacion.ConfiguracionServicio;
import vic.aplicacion.VideojuegoRepositorioFactory;
import vic.aplicacion.VideojuegoSalidaFactory;
import vic.presentacion.VideojuegoSalida;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            String archivoConfig = (args.length > 0) ? args[0] : "config.json";
            Configuracion config = ConfiguracionServicio.leer(archivoConfig);

            VideojuegoRepositorio repo = VideojuegoRepositorioFactory.get(config);
            List<Videojuego> lista = repo.getAll();

            VideojuegoSalida salida = VideojuegoSalidaFactory.get(config, repo);
            salida.show(lista);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


