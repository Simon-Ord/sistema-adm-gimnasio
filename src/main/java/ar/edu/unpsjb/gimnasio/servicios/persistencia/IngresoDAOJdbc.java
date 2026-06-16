package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import ar.edu.unpsjb.gimnasio.dominio.modelo.Ingreso;

import java.sql.*;

public class IngresoDAOJdbc implements IngresoDAO {

    @Override
    public void guardar(Ingreso ingreso) {
        String sql = "INSERT INTO Ingreso (id_socio, fecha, hora) VALUES (?, ?, ?)";

        try (Connection c = ConexionDB.obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, ingreso.getIdSocio());
            ps.setDate(2, Date.valueOf(ingreso.getFecha()));
            ps.setTime(3, Time.valueOf(ingreso.getHora()));
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar ingreso", e);
        }
    }
}
