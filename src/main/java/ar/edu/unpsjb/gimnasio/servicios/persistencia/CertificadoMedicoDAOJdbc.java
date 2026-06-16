package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import ar.edu.unpsjb.gimnasio.dominio.modelo.CertificadoMedico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CertificadoMedicoDAOJdbc implements CertificadoMedicoDAO {

    @Override
    public List<CertificadoMedico> buscarPorSocio(int idSocio) {
        String sql = "SELECT fecha_emision, fecha_vencimiento FROM CertificadoMedico WHERE id_socio = ?";
        List<CertificadoMedico> lista = new ArrayList<>();

        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, idSocio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new CertificadoMedico(
                            rs.getDate("fecha_emision").toLocalDate(),
                            rs.getDate("fecha_vencimiento").toLocalDate()));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar certificados del socio", e);
        }
        return lista;
    }
}
