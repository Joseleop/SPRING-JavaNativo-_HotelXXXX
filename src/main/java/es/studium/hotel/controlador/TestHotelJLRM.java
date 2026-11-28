package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.modelo.ClientePersistenciaJLRM;
import es.studium.hotel.modelo.ConexionBD;
import es.studium.hotel.vista.VistaConsola;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
//Código de prueba
        //int resultado = ClientePersistenciaJLRM.crearCliente("Prueba", "Java Uno", "java@prueba.com", "11111111A", "clave1");
        //vista.mostrarMensaje("Resultado de crearCliente: " + resultado);

        //vista.mostrarMensaje("nombre -> " + ClientePersistenciaJLRM.esCampoValido("nombre"));
        //vista.mostrarMensaje("email -> " + ClientePersistenciaJLRM.esCampoValido("email"));
        //vista.mostrarMensaje("idCliente -> " + ClientePersistenciaJLRM.esCampoValido("idCliente"));
        //vista.mostrarMensaje("clave -> " + ClientePersistenciaJLRM.esCampoValido(null));

        vista.mostrarMensaje("Nombre del cliente 2: " + ClientePersistenciaJLRM.leerCliente(2, "nombre"));
        vista.mostrarMensaje("Cliente inexistente: " + ClientePersistenciaJLRM.leerCliente(999, "nombre"));
        vista.mostrarMensaje("Campo inválido: " + ClientePersistenciaJLRM.leerCliente(2, "telefono"));
    }
}
