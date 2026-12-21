package vic.presentacion;

import vic.dominio.Videojuego;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VideojuegoTabla {
    private JScrollPane panel;

    public VideojuegoTabla(List<Videojuego> lista) {
        String[] columnas = {"ID", "Nombre", "Plataforma", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Videojuego juego : lista) {
            Object[] fila = {
                juego.getId(),
                juego.getNombre(),
                juego.getPlataforma(),
                juego.getPrecio()
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }

    public JScrollPane getPanel() {
        return panel;
    }
}
