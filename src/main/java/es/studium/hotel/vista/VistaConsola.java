package es.studium.hotel.vista;

import es.studium.hotel.modelo.ClienteJLRM;

public class VistaConsola {
    private static final int ANCHO = 50;

    public void mostrarTitulo(String texto) {
        System.out.println("=".repeat(ANCHO));
        System.out.println(" " + texto.toUpperCase());
        System.out.println("=".repeat(ANCHO));
    }

    public void mostrarMensaje(String texto) {
        System.out.println(">> " + texto);
    }

    public void mostrarError(String texto) {
        System.out.println("[ERROR] - " + texto);
    }

    public void mostrarCliente(ClienteJLRM cliente) {
        System.out.println("ID: "+cliente.getIdCliente());
        System.out.println("Nombre: "+cliente.getNombre());
        System.out.println("Apellidos: "+cliente.getApellidos());
        System.out.println("Email: "+cliente.getEmail());
        System.out.println("DNI: "+cliente.getDni());
        System.out.println("Clave: "+cliente.getClave());
        System.out.println("_".repeat(ANCHO));
    }
}
