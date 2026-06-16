package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import ar.edu.unpsjb.gimnasio.dominio.modelo.CertificadoMedico;
import java.util.List;

public interface CertificadoMedicoDAO {
    List<CertificadoMedico> buscarPorSocio(int idSocio);
}
