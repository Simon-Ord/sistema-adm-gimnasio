package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import ar.edu.unpsjb.gimnasio.dominio.modelo.Socio;

public interface SocioDAO {
    Socio buscarPorIdTarjeta(String idTarjeta);
}
