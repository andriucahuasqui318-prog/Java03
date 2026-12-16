package vic.aplicacion;

import vic.infraestructura.VideojuegoRepositorio;
import vic.infraestructura.VideojuegoRepositorioTXT;
import vic.infraestructura.VideojuegoRepositorioJSON;

public class VideojuegoRepositorioFactory {

    public static VideojuegoRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo) {
            case "TXT" -> { return new VideojuegoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new VideojuegoRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Error al crear el repositorio"); }
        }
    }
}
