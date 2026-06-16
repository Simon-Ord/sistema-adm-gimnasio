package ar.edu.unpsjb.gimnasio.servicios.persistencia;

import java.io.IOException;
import java.io.InputStream;
import java.security.Security;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {

    static {
        // Habilita TLS 1.0 y sus cipher suites legacy, requeridos por SQL Server 2014
        Security.setProperty("jdk.tls.disabledAlgorithms", "");
    }

    private static final Properties props = new Properties();

    static {
        try (InputStream is = ConexionDB.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (is == null) throw new RuntimeException("No se encontró db.properties");
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar db.properties", e);
        }
    }

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password"));
    }
}
