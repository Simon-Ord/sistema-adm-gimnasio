package ar.edu.unpsjb.gimnasio.dominio.controlador;

import ar.edu.unpsjb.gimnasio.dominio.modelo.Ingreso;
import ar.edu.unpsjb.gimnasio.dominio.modelo.Socio;
import ar.edu.unpsjb.gimnasio.presentacion.ingresos.VistaIngreso;
import ar.edu.unpsjb.gimnasio.servicios.integracion.rfid.ILectorRFID;
import ar.edu.unpsjb.gimnasio.servicios.persistencia.IngresoDAO;
import ar.edu.unpsjb.gimnasio.servicios.persistencia.SocioDAO;

import java.time.LocalDateTime;

public class ControladorIngreso {

    private final VistaIngreso vista;
    private final ILectorRFID lectorRFID;
    private final SocioDAO socioDAO;
    private final IngresoDAO ingresoDAO;

    public ControladorIngreso(VistaIngreso vista,
                              ILectorRFID lectorRFID,
                              SocioDAO socioDAO,
                              IngresoDAO ingresoDAO) {
        this.vista      = vista;
        this.lectorRFID = lectorRFID;
        this.socioDAO   = socioDAO;
        this.ingresoDAO = ingresoDAO;
    }

    // Operación de sistema del DSS
    public void validarIngresoSocio(String idTarjeta) {
        // RN-10: UID no reconocido → acceso denegado, sin registrar ingreso
        Socio socio = socioDAO.buscarPorIdTarjeta(idTarjeta);
        if (socio == null) {
            vista.mostrarError();
            return;
        }

        boolean certVigente = socio.certificadoVigente();

        switch (socio.getEstado()) {
            case SUSPENDIDO, BAJA ->
                vista.mostrarAlerta("Socio en estado " + socio.getEstado().name().toLowerCase());

            case MOROSO -> {
                // Moroso puede ingresar; se alerta con deuda y estado de cert (RN-07 informativo)
                registrar(socio);
                vista.mostrarAlerta(socio, socio.getDeuda(), certVigente);
            }

            case ACTIVO -> {
                registrar(socio);
                vista.mostrarResultado(socio, certVigente);
            }
        }
    }

    private void registrar(Socio socio) {
        Ingreso ingreso = socio.registrarIngreso(LocalDateTime.now());
        ingresoDAO.guardar(ingreso);
    }
}
