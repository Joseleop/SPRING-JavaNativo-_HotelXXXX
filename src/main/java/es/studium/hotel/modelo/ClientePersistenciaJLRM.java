package es.studium.hotel.modelo;

public class ClientePersistenciaJLRM {
    public static int crearCliente(String nombre, String apellidos, String email, String dni,
                                   String clave) {
        /* Devuelve el id del nuevo cliente */
        return -1;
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
