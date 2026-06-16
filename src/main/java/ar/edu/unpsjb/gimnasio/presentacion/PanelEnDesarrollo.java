package ar.edu.unpsjb.gimnasio.presentacion;

import javax.swing.*;
import java.awt.*;

public class PanelEnDesarrollo extends JPanel {

    public PanelEnDesarrollo(String nombreModulo) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(4, 0, 4, 0);
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel lblModulo = new JLabel(nombreModulo);
        lblModulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        add(lblModulo, gbc);

        gbc.gridy = 1;
        JLabel lblAviso = new JLabel("Módulo en desarrollo");
        lblAviso.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        lblAviso.setForeground(Color.GRAY);
        add(lblAviso, gbc);
    }
}
