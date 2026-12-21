package vic.presentacion;

import vic.dominio.Videojuego;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;

public class VideojuegoVentana implements VideojuegoSalida {
    private String titulo;
    private int largo;
    private int alto;

    public VideojuegoVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    @Override
    public void show(List<Videojuego> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout());

        VideojuegoFormulario formulario = new VideojuegoFormulario();
        VideojuegoTabla tabla = new VideojuegoTabla(lista);

        ventana.add(formulario.getPanel(), BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}
