
package vic;

import vic.dominio.Configuracion;
import vic.dominio.Videojuego;
import vic.infraestructura.VideojuegoRepositorio;
import vic.aplicacion.ConfiguracionServicio;
import vic.aplicacion.VideojuegoRepositorioFactory;
import vic.presentacion.VideojuegoSalida;
import vic.presentacion.VideojuegoConsola;
import vic.presentacion.VideojuegoHTML;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            Configuracion config = ConfiguracionServicio.leer("config.json");

            VideojuegoRepositorio repo = VideojuegoRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo()
            );
            List<Videojuego> lista = repo.getAll();

            VideojuegoSalida salida;
            if (config.getTipoSalida().equalsIgnoreCase("CONSOLA")) {
                salida = new VideojuegoConsola();
            } else if (config.getTipoSalida().equalsIgnoreCase("HTML")) {
                salida = new VideojuegoHTML(config.getNombreArchivoHTML());
            } else {
                System.out.println("Error: Tipo de salida no soportado en config.json");
                return;
            }

            salida.show(lista);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
