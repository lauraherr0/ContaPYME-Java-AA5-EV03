package co.contapyme;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

final class UsuarioDAO {
    boolean registrar(Usuario usuario) throws SQLException {
        // Los parámetros se enlazan por separado del texto SQL.
        try (var conexion = Conexion.abrir();
             var consulta = conexion.prepareStatement("INSERT INTO cuenta (usuario, clave) VALUES (?, ?)")) {
            consulta.setString(1, usuario.nombre());
            consulta.setString(2, usuario.hash());
            consulta.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException duplicado) {
            if (duplicado.getErrorCode() == 1062) {
                return false;
            }
            throw duplicado;
        }
    }

    Usuario buscar(String nombre) throws SQLException {
        try (var conexion = Conexion.abrir();
             var consulta = conexion.prepareStatement("SELECT usuario, clave FROM cuenta WHERE usuario = ?")) {
            consulta.setString(1, nombre);
            try (var filas = consulta.executeQuery()) {
                return filas.next() ? new Usuario(filas.getString(1), filas.getString(2)) : null;
            }
        }
    }
}
