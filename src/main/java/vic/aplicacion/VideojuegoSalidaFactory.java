package vic.aplicacion;

import vic.dominio.Configuracion;
import vic.presentacion.VideojuegoConsola;
import vic.presentacion.VideojuegoHTML;
import vic.presentacion.VideojuegoSalida;
import vic.presentacion.VideojuegoVentana;

public class VideojuegoSalidaFactory {

    public static VideojuegoSalida get(Configuracion config) {
        switch (config.getTipoSalida().toUpperCase()) {
            case "CONSOLA" -> { return new VideojuegoConsola(); }
            case "HTML" -> { return new VideojuegoHTML(config.getNombreArchivoHTML()); }
            case "VENTANA" -> {
                return new VideojuegoVentana(
                    config.getTituloVentana(),
                    config.getLargoVentana(),
                    config.getAltoVentana()
                );
            }
            default -> { throw new RuntimeException("El tipo de salida no está disponible"); }
        }
    }
}
