package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;

public class TestHotelJLRM {
    static void main() {
        ClienteJLRM clientePrueba = new ClienteJLRM("Leo", "Ruiz Prueba", "leo@prueba.com", "12345678Z", "clave123");
        System.out.println(clientePrueba);
        clientePrueba.setIdCliente(7);
        System.out.println(clientePrueba);
    }
}
