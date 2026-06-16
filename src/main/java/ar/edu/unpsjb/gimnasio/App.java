package ar.edu.unpsjb.gimnasio;

import ar.edu.unpsjb.gimnasio.dominio.controlador.ControladorIngreso;
import ar.edu.unpsjb.gimnasio.presentacion.MainFrame;
import ar.edu.unpsjb.gimnasio.presentacion.ingresos.VistaIngreso;
import ar.edu.unpsjb.gimnasio.servicios.integracion.rfid.LectorRFIDMock;
import ar.edu.unpsjb.gimnasio.servicios.persistencia.*;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            // Servicios técnicos
            CertificadoMedicoDAO certDAO   = new CertificadoMedicoDAOJdbc();
            SocioDAO             socioDAO  = new SocioDAOJdbc(certDAO);
            IngresoDAO           ingresoDAO = new IngresoDAOJdbc();

            // Integración RFID (mock para la demo)
            LectorRFIDMock lector = new LectorRFIDMock();
            lector.iniciar();

            // Módulo Ingresos: vista + controlador
            VistaIngreso vistaIngreso = new VistaIngreso(lector);
            ControladorIngreso controller = new ControladorIngreso(vistaIngreso, lector, socioDAO, ingresoDAO);
            vistaIngreso.setController(controller);

            // Ventana principal
            new MainFrame(vistaIngreso).setVisible(true);
        });
    }
}
