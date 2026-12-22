package vic.presentacion;

import vic.dominio.Videojuego;
import vic.infraestructura.VideojuegoRepositorio;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class VideojuegoVentana implements VideojuegoSalida {
    private VideojuegoRepositorio repo;
    private String titulo;
    private int largo;
    private int alto;

    public VideojuegoVentana(VideojuegoRepositorio repo, String titulo, int largo, int alto) {
        this.repo = repo;
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    @Override
    public void show(List<Videojuego> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Videojuego> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout());

        VideojuegoTabla tabla = new VideojuegoTabla(lista);
        VideojuegoFormulario formulario = new VideojuegoFormulario();

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {
                    Videojuego juego = tabla.getVideojuegoSeleccionado();
                    if (juego != null) {
                        formulario.cargarDatos(juego);
                    }
                }
            }
        );

        formulario.getBtnGrabar().addActionListener(
            e -> {
                try {
                    Videojuego juego = formulario.leerDatos();
                    repo.grabar(juego);
                    JOptionPane.showMessageDialog(ventana, "Videojuego grabado correctamente");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ventana, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        );

        ventana.setVisible(true);
    }
}

