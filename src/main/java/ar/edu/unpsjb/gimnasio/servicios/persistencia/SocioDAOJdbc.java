package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import ar.edu.unpsjb.gimnasio.dominio.modelo.CertificadoMedico;
import ar.edu.unpsjb.gimnasio.dominio.modelo.EstadoSocio;
import ar.edu.unpsjb.gimnasio.dominio.modelo.Socio;

import java.sql.*;
import java.util.List;

public class SocioDAOJdbc implements SocioDAO {

    private final CertificadoMedicoDAO certDAO;

    public SocioDAOJdbc(CertificadoMedicoDAO certDAO) {
        this.certDAO = certDAO;
    }

    @Override
    public Socio buscarPorIdTarjeta(String idTarjeta) {
        String sql = """
                SELECT s.id, s.nombre, s.apellido, s.dni, s.estado
                FROM Socio s
                JOIN TarjetaRFID t ON t.id_socio = s.id
                WHERE t.uid = ? AND t.estado = 'ACTIVA'
                """;

        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, idTarjeta);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;

                Socio socio = new Socio(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("dni"),
                        EstadoSocio.valueOf(rs.getString("estado")));

                List<CertificadoMedico> certs = certDAO.buscarPorSocio(socio.getId());
                certs.forEach(socio::agregarCertificado);

                return socio;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar socio por tarjeta RFID", e);
        }
    }
}
