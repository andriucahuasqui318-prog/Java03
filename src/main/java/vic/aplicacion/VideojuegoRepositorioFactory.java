package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.infraestructura.VideojuegoRepositorio;
import vic.infraestructura.VideojuegoRepositorioDB;
import vic.infraestructura.VideojuegoRepositorioJSON;
import vic.infraestructura.VideojuegoRepositorioTXT;

public class VideojuegoRepositorioFactory {

    public static VideojuegoRepositorio get(Configuracion config) {
        switch (config.getTipoArchivo().toUpperCase()) {
            case "TXT" -> { return new VideojuegoRepositorioTXT(config.getNombreArchivo()); }
            case "JSON" -> { return new VideojuegoRepositorioJSON(config.getNombreArchivo()); }
            case "DB", "MYSQL" -> {
                return new VideojuegoRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }
            default -> { throw new RuntimeException("Tipo de archivo no soportado"); }
        }
    }
}
