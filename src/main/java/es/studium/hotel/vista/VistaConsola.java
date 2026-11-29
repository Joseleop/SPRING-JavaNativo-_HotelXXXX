package es.studium.hotel.vista;

import es.studium.hotel.modelo.ClienteJLRM;

import java.util.Scanner;

/** Vista: todo lo que se muestra o se lee por consola pasa por aquí. */
public class VistaConsola {
    // Ancho de las líneas separadoras
    private static final int ANCHO = 50;
    // No se cierra: cerraría System.in para todo el programa
    private final Scanner teclado = new Scanner(System.in);

    /** Título destacado entre líneas. */
    public void mostrarTitulo(String texto) {
        System.out.println("=".repeat(ANCHO));
        System.out.println(" " + texto.toUpperCase());
        System.out.println("=".repeat(ANCHO));
    }

    /** Mensaje normal. */
    public void mostrarMensaje(String texto) {
        System.out.println(">> " + texto);
    }

    /** Mensaje de error (por System.out para que salga en orden). */
    public void mostrarError(String texto) {
        System.out.println("[ERROR] - " + texto);
    }

    /** Datos del cliente, uno por línea. */
    public void mostrarCliente(ClienteJLRM cliente) {
        System.out.println("ID: "+cliente.getIdCliente());
        System.out.println("Nombre: "+cliente.getNombre());
        System.out.println("Apellidos: "+cliente.getApellidos());
        System.out.println("Email: "+cliente.getEmail());
        System.out.println("DNI: "+cliente.getDni());
        System.out.println("Clave: "+cliente.getClave());
        System.out.println("_".repeat(ANCHO));
    }

    /** Para hasta que se pulse Intro (para hacer capturas). */
    public void pausarPrograma() {
        System.out.print("Pulsa Intro para continuar...");
        teclado.nextLine();
    }
}
