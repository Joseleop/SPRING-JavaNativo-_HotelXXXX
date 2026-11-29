package es.studium.hotel.modelo;

import java.sql.*;

/** Operaciones CRUD de los clientes contra la BD (modelo). */
public class ClientePersistenciaJLRM {
    /**
     * Inserta un cliente nuevo.
     * @return el id generado, o -1 si falla
     */
    public static int crearCliente(String nombre, String apellidos, String email, String dni,
                                   String clave) {
        String sql = "INSERT INTO clientejlrm (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
        // try-with-resources: conexión y ps se cierran solos al salir
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, email);
            ps.setString(4, dni);
            ps.setString(5, clave);
            ps.executeUpdate();

            // El id generado viene en un ResultSet de una fila y una columna
            try (ResultSet resultado = ps.getGeneratedKeys()) {
                if (resultado.next()) {
                    return resultado.getInt(1);
                }
            }
            return -1;
        } catch (SQLException e) {
            return -1;
        }
    }

    /** Lista blanca de columnas: solo deja pasar nombres de campo conocidos. */
    private static boolean esCampoValido(String campo) {
        if ("nombre".equals(campo) || "apellidos".equals(campo) || "email".equals(campo) || "dni".equals(campo) || "clave".equals(campo)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Lee un campo de un cliente.
     * @return el valor, o null si no existe, el campo no vale o falla
     */
    public static String leerCliente(int idCliente, String campo) {
        if (!esCampoValido(campo)) {
            return null;
        }
        // campo va concatenado (un ? no sirve para columnas): por eso se valida antes
        String sql = "SELECT " + campo + " FROM clientejlrm WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ps.executeQuery();

            // El cursor empieza antes de la 1ª fila: next() la busca
            try (ResultSet resultado = ps.getResultSet()) {
                if (resultado.next()) {
                    return resultado.getString(1);
                }
            }
            return null;
        } catch (SQLException e) {
            return null;
        }

    }

    /**
     * Cambia un campo de un cliente.
     * @return true si se ha cambiado alguna fila
     */
    public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {
        if (!esCampoValido(campo)) {
            return false;
        }
        String sql = "UPDATE clientejlrm SET " + campo + " = ? WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, nuevoValor);
            ps.setInt(2, idCliente);
            // Si el id no existe no hay error: solo afecta a 0 filas
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            return false;
        }
    }

    /**
     * Borra un cliente.
     * @return true si se ha borrado alguna fila
     */
    public static boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientejlrm WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            return false;
        }
    }
}
