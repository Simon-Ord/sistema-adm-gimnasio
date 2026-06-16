package ar.edu.unpsjb.gimnasio.presentacion.ingresos;

import ar.edu.unpsjb.gimnasio.dominio.controlador.ControladorIngreso;
import ar.edu.unpsjb.gimnasio.dominio.modelo.Socio;
import ar.edu.unpsjb.gimnasio.servicios.integracion.rfid.LectorRFIDMock;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class VistaIngreso extends JPanel {

    private ControladorIngreso controller;
    private final LectorRFIDMock lectorMock;

    private final JTextField campUID    = new JTextField(20);
    private final JButton    btnValidar = new JButton("Validar Ingreso");
    private final JLabel     lblEstado  = new JLabel(" ");
    private final JTextArea  areaInfo   = new JTextArea(6, 30);

    public VistaIngreso(LectorRFIDMock lectorMock) {
        this.lectorMock = lectorMock;
        construirUI();
    }

    public void setController(ControladorIngreso controller) {
        this.controller = controller;
    }

    // ----------------------------------------------------------------
    // Métodos de contrato (DCD)
    // ----------------------------------------------------------------

    public void mostrarResultado(Socio socio, boolean certVigente) {
        lblEstado.setForeground(new Color(0, 128, 0));
        lblEstado.setText("ACCESO PERMITIDO");
        areaInfo.setText(
                "Socio: " + socio.getNombre() + " " + socio.getApellido() + "\n" +
                "DNI:   " + socio.getDni() + "\n" +
                "Estado: ACTIVO\n" +
                "Certificado médico: " + (certVigente ? "VIGENTE" : "VENCIDO / SIN PRESENTAR"));
    }

    // Alerta para socio MOROSO (RN-07: cert es informativo, nunca bloquea)
    public void mostrarAlerta(Socio socio, BigDecimal deuda, boolean certVigente) {
        lblEstado.setForeground(new Color(200, 130, 0));
        lblEstado.setText("ACCESO CON ALERTA — MOROSO");
        areaInfo.setText(
                "Socio: " + socio.getNombre() + " " + socio.getApellido() + "\n" +
                "DNI:   " + socio.getDni() + "\n" +
                "Estado: MOROSO\n" +
                "Deuda:  $" + deuda + "\n" +
                "Certificado médico: " + (certVigente ? "VIGENTE" : "VENCIDO / SIN PRESENTAR"));
    }

    // Alerta para acceso denegado (SUSPENDIDO / BAJA)
    public void mostrarAlerta(String causa) {
        lblEstado.setForeground(Color.RED);
        lblEstado.setText("ACCESO DENEGADO");
        areaInfo.setText("Causa: " + causa);
    }

    // Error por tarjeta RFID desconocida (RN-10)
    public void mostrarError() {
        lblEstado.setForeground(Color.RED);
        lblEstado.setText("TARJETA NO RECONOCIDA");
        areaInfo.setText("El UID no está registrado en el sistema.\nAcceso denegado.");
    }

    // ----------------------------------------------------------------
    // Construcción de la UI
    // ----------------------------------------------------------------

    private void construirUI() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        areaInfo.setEditable(false);
        areaInfo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        lblEstado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));

        JPanel panelEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelEntrada.add(new JLabel("UID Tarjeta:"));
        panelEntrada.add(campUID);
        panelEntrada.add(btnValidar);

        // Los tres componentes apilados arriba; el espacio sobrante queda debajo
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.add(panelEntrada);
        panelSuperior.add(Box.createRigidArea(new Dimension(0, 8)));
        panelSuperior.add(lblEstado);
        panelSuperior.add(Box.createRigidArea(new Dimension(0, 6)));
        panelSuperior.add(new JScrollPane(areaInfo));

        add(panelSuperior, BorderLayout.NORTH);

        btnValidar.addActionListener(e -> onValidar());
        campUID.addActionListener(e -> onValidar());
    }

    private void onValidar() {
        String uid = campUID.getText().trim();
        if (uid.isEmpty()) return;
        lectorMock.setUidSimulado(uid);
        controller.validarIngresoSocio(lectorMock.tarjetaDetectada());
    }
}
