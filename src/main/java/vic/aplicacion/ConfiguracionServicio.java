package vic.aplicacion;

import vic.dominio.Configuracion;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class ConfiguracionServicio {

    public static Configuracion leer(String rutaArchivo) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(new File(rutaArchivo), Configuracion.class);
    }
}
