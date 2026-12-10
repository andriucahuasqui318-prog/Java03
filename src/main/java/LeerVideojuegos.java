import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.List;

public class LeerVideojuegos {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File archivoJson = new File("videojuegos.json");

            List<Videojuego> listaJuegos = mapper.readValue(archivoJson, new TypeReference<List<Videojuego>>() {});

            System.out.println("=== LISTA DE VIDEOJUEGOS DESDE JSON ===");
            for (Videojuego juego : listaJuegos) {
                System.out.println(juego);
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
        }
    }
}
