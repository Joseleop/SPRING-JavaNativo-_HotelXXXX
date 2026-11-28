package es.studium.hotel.modelo;

import java.sql.*;

public class ClientePersistenciaJLRM {
    public static int crearCliente(String nombre, String apellidos, String email, String dni,
                                   String clave) {
        String sql = "INSERT INTO clientejlrm (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, email);
            ps.setString(4, dni);
            ps.setString(5, clave);
            ps.executeUpdate();
            ps.getGeneratedKeys();

            try (ResultSet id = ps.getGeneratedKeys()) {
                if (id.next()) {
                    return id.getInt(1);
                }
            }
            return -1;
        } catch (SQLException e) {
            return -1;
        }
    }

    public static String leerCliente(int idCliente, String campo) {
    /* Devuelve el valor de la columna "campo" del cliente identificado por "idCliente" */
        return null;
    }

    public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
/* Actualiza el valor de la columna "campo" del cliente identificado por "idCliente". Devuelve true si se ha logrado actualizar. */
        return false;
    }

    public static boolean eliminarCliente(int idCliente) {
/* Elimina el cliente identificado por "idCliente". Devuelve true si se ha logrado
eliminar. */
        return false;
    }
}
