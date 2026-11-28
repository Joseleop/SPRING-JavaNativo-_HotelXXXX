package es.studium.hotel.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost/hoteljlrm";
    private static final String USER_BD = "hoteljlrm_user";
    private static final String PASS_BD = "master1234";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL,USER_BD, PASS_BD);
    }
}
