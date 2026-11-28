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

    private static boolean esCampoValido(String campo){
        if("nombre".equals(campo) || "apellidos".equals(campo) || "email".equals(campo) || "dni".equals(campo) || "clave".equals(campo)){
            return true;
        } else {
            return false;
        }
    }
    public static String leerCliente(int idCliente, String campo) {
        if(!esCampoValido(campo)){
            return null;
        }
        String sql = "SELECT " + campo + " FROM clientejlrm WHERE idCliente = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
        PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setInt(1, idCliente);
            ps.executeQuery();

            try (ResultSet resultado = ps.getResultSet()){
                if(resultado.next()){
                    return resultado.getString(1);
                }
            }
            return null;
        } catch (SQLException e) {
            return null;
        }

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
