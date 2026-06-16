package ar.edu.unpsjb.gimnasio.presentacion;

import ar.edu.unpsjb.gimnasio.presentacion.ingresos.VistaIngreso;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final String[] MODULOS = {
        "Socios", "Planes", "Actividades", "Profesores", "Cobranzas", "Ingresos", "Reportes"
    };
    private static final String CLAVE_INGRESOS = "Ingresos";

    private final CardLayout cardLayout   = new CardLayout();
    private final JPanel     panelCentral = new JPanel(cardLayout);

    public MainFrame(VistaIngreso vistaIngreso) {
        super("Sistema de Gestión — Gimnasio");
        registrarPaneles(vistaIngreso);
        construirUI();
    }

    private void registrarPaneles(VistaIngreso vistaIngreso) {
        for (String modulo : MODULOS) {
            if (modulo.equals(CLAVE_INGRESOS)) {
                panelCentral.add(vistaIngreso, CLAVE_INGRESOS);
            } else {
                panelCentral.add(new PanelEnDesarrollo(modulo), modulo);
            }
        }
    }

    private void construirUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(800, 500));

        add(crearNavLateral(), BorderLayout.WEST);
        add(panelCentral,      BorderLayout.CENTER);

        // Mostrar primer módulo al arrancar
        cardLayout.show(panelCentral, MODULOS[0]);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearNavLateral() {
        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBackground(new Color(45, 55, 72));
        nav.setBorder(BorderFactory.createEmptyBorder(16, 8, 16, 8));
        nav.setPreferredSize(new Dimension(150, 0));

        for (String modulo : MODULOS) {
            JButton btn = crearBotonNav(modulo);
            btn.addActionListener(e -> cardLayout.show(panelCentral, modulo));
            nav.add(btn);
            nav.add(Box.createRigidArea(new Dimension(0, 4)));
        }
        return nav;
    }

    private JButton crearBotonNav(String texto) {
        JButton btn = new JButton(texto);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(74, 85, 104));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        return btn;
    }
}
