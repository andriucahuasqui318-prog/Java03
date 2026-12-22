package vic.presentacion;

import vic.dominio.Videojuego;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VideojuegoFormulario {
    private JPanel panel;

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPlataforma;
    private JTextField txtPrecio;

    private JButton btnConsultar;
    private JButton btnGrabar;
    private JButton btnBorrar;

    public VideojuegoFormulario() {
        panel = new JPanel(new BorderLayout());

        txtId = new JTextField(12);
        txtNombre = new JTextField(12);
        txtPlataforma = new JTextField(12);
        txtPrecio = new JTextField(12);

        btnConsultar = new JButton("Consultar");
        btnGrabar = new JButton("Grabar");
        btnBorrar = new JButton("Borrar");

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(txtId);

        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Plataforma:"));
        panelCampos.add(txtPlataforma);

        panelCampos.add(new JLabel("Precio:"));
        panelCampos.add(txtPrecio);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnConsultar);
        panelBotones.add(btnGrabar);
        panelBotones.add(btnBorrar);

        panel.add(panelCampos, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);
    }

    public JPanel getPanel() { return panel; }
    public JButton getBtnConsultar() { return btnConsultar; }
    public JButton getBtnGrabar() { return btnGrabar; }
    public JButton getBtnBorrar() { return btnBorrar; }

    public Videojuego leerDatos() {
        int id = Integer.parseInt(this.txtId.getText().trim());
        String nombre = this.txtNombre.getText();
        String plataforma = this.txtPlataforma.getText();
        double precio = Double.parseDouble(this.txtPrecio.getText().trim());

        return new Videojuego(id, nombre, plataforma, precio);
    }

    public void cargarDatos(Videojuego juego) {
        this.txtId.setText(String.valueOf(juego.getId()));
        this.txtNombre.setText(juego.getNombre());
        this.txtPlataforma.setText(juego.getPlataforma());
        this.txtPrecio.setText(String.valueOf(juego.getPrecio()));
    }
}

