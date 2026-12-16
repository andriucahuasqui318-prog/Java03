
package vic.presentacion;

import vic.dominio.Videojuego;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class VideojuegoHTML implements VideojuegoSalida {
    private String nombreArchivoHTML;

    public VideojuegoHTML() {
        this.nombreArchivoHTML = "salida.html";
    }

    public VideojuegoHTML(String nombreArchivoHTML) {
        this.nombreArchivoHTML = nombreArchivoHTML;
    }

    @Override
    public void show(List<Videojuego> lista) throws Exception {
        String html = "<html><head><meta charset='UTF-8'><title>Videojuegos</title></head><body>";
        html += "<h2>Lista de Videojuegos</h2>";
        html += "<table border='1'>";
        html += "<tr><th>ID</th><th>Nombre</th><th>Plataforma</th><th>Precio</th></tr>";

        for (Videojuego juego : lista) {
            html += "<tr>";
            html += "<td>" + juego.getId() + "</td>";
            html += "<td>" + juego.getNombre() + "</td>";
            html += "<td>" + juego.getPlataforma() + "</td>";
            html += "<td>$" + juego.getPrecio() + "</td>";
            html += "</tr>";
        }

        html += "</table></body></html>";

        Files.writeString(Path.of(nombreArchivoHTML), html);
        System.out.println("Reporte guardado en " + nombreArchivoHTML);
    }
}
