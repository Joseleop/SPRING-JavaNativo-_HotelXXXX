package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.modelo.ConexionBD;
import es.studium.hotel.vista.VistaConsola;

import java.sql.Connection;
import java.sql.SQLException;

public class TestHotelJLRM {
    static void main() {
        VistaConsola vista = new VistaConsola();

        //Código de prueba que crea un nuevo cliente y pureba los resultados de la consola
        ClienteJLRM clientePrueba = new ClienteJLRM("Leo", "Ruiz Prueba", "leo@prueba.com", "12345678Z", "clave123");
        vista.mostrarTitulo("Prueba de la vista");
        vista.mostrarMensaje("Esto es un mensaje normal");
        vista.mostrarError("Esto es un error de prueba");

        vista.mostrarCliente(clientePrueba);
        clientePrueba.setIdCliente(7);
        vista.mostrarCliente(clientePrueba);

        //Código de prueba que testea la conexión
        try (Connection conexion = ConexionBD.obtenerConexion()) {
            vista.mostrarMensaje("Conexión correcta con la base de datos");
        } catch (SQLException e) {
            vista.mostrarError("No se pudo conectar: " + e.getMessage());
        }
    }
}
