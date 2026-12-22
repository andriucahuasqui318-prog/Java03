package vic.presentacion;

import vic.dominio.Videojuego;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VideojuegoTabla {
    private JScrollPane panel;
    private JTable tabla;
    private List<Videojuego> lista;

    public VideojuegoTabla(List<Videojuego> lista) {
        this.lista = lista;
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

        tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }

    public JScrollPane getPanel() { return panel; }
    public JTable getTabla() { return tabla; }

    public Videojuego getVideojuegoSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0 && fila < lista.size()) {
            return lista.get(fila);
        }
        return null;
    }
}
