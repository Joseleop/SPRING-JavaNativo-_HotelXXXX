package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.vista.VistaConsola;

public class TestHotelJLRM {
    static void main() {
        VistaConsola vista = new VistaConsola();

        ClienteJLRM clientePrueba = new ClienteJLRM("Leo", "Ruiz Prueba", "leo@prueba.com", "12345678Z", "clave123");
        vista.mostrarTitulo("Prueba de la vista");
        vista.mostrarMensaje("Esto es un mensaje normal");
        vista.mostrarError("Esto es un error de prueba");

        vista.mostrarCliente(clientePrueba);
        clientePrueba.setIdCliente(7);
        vista.mostrarCliente(clientePrueba);
    }
}
