package vic.presentacion;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VideojuegoFormulario {
    private JPanel panel;

    public VideojuegoFormulario() {
        panel = new JPanel(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCampos.add(new JLabel("ID:"));
        panelCampos.add(new JTextField(12));

        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(new JTextField(12));

        panelCampos.add(new JLabel("Plataforma:"));
        panelCampos.add(new JTextField(12));

        panelCampos.add(new JLabel("Precio:"));
        panelCampos.add(new JTextField(12));

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(new JButton("Consultar"));
        panelBotones.add(new JButton("Grabar"));
        panelBotones.add(new JButton("Borrar"));

        panel.add(panelCampos, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);
    }

    public JPanel getPanel() {
        return panel;
    }
}
