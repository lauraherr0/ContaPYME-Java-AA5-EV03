package co.contapyme;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

final class Conexion {
    static Connection abrir() throws SQLException {
        // Las credenciales de MySQL se obtienen del entorno de Tomcat.
        String clave = System.getenv("MYSQL_PASSWORD");
        if (clave == null) {
            throw new SQLException("Configura MYSQL_PASSWORD antes de iniciar Tomcat.");
        }
        return DriverManager.getConnection(
            System.getenv().getOrDefault("MYSQL_URL", "jdbc:mysql://127.0.0.1:3307/contapyme_acceso"),
            System.getenv().getOrDefault("MYSQL_USER", "root"), clave);
    }
}
