package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.modelo.ClientePersistenciaJLRM;
import es.studium.hotel.vista.VistaConsola;

/**
 * Clase principal del programa. Hace de controlador en el MVC:
 * pide los datos al modelo (ClientePersistenciaJLRM) y le dice a la vista
 * (VistaConsola) qué tiene que mostrar.
 * Prueba las cuatro operaciones CRUD sobre los clientes del hotel.
 */
public class TestHotelJLRM {

    // Una sola vista para toda la clase: la usan todos los métodos
    static VistaConsola vista = new VistaConsola();

    /**
     * Punto de arranque del programa. Se lee como un índice:
     * cada bloque es una etapa de la prueba (crear, leer, actualizar, eliminar).
     */
    static void main() {

        vista.mostrarTitulo("Creación de clientes");

        int[] idsCreados = crearClientes();
        int idCliente1 = idsCreados[0];
        int idCliente2 = idsCreados[1];
        int idCliente3 = idsCreados[2];

        vista.mostrarTitulo("Clientes guardados en la base de datos");

        mostrarClientes(idsCreados);

        vista.mostrarTitulo("Actualización de cliente");

        String campoActualizar = "email";
        String nuevoEmail = "dulcinea.nuevo@email.com";
        actualizarCampoCliente(idCliente2, campoActualizar, nuevoEmail);

        vista.mostrarTitulo("Eliminación de cliente");
        int idClienteAEliminar = idCliente3;
        eliminarClienteYComprobar(idClienteAEliminar);

        vista.mostrarTitulo("Estado final de la base de datos");
        int[] idsFinales = {idCliente1, idCliente2};
        mostrarClientes(idsFinales);

        vista.mostrarTitulo("Fin del programa");
    }

    /**
     * Lee de la base de datos cada cliente de la lista y lo muestra por la vista.
     * Si alguno no existe, muestra un error en su lugar.
     *
     * @param ids los ids de los clientes que se quieren mostrar
     */
    private static void mostrarClientes(int[] ids) {
        for (int id : ids) {
            ClienteJLRM clienteLeido = leerClienteDesdeBD(id);
            if (clienteLeido == null) {
                vista.mostrarError("No se encontró el cliente con id " + id);
            } else {
                vista.mostrarCliente(clienteLeido);
            }
        }
    }

    /**
     * Lee de la base de datos todos los campos de un cliente
     * y los junta en un objeto ClienteJLRM.
     *
     * @param idCliente el id del cliente que se quiere leer
     * @return el cliente leído, o null si no existe o ha habido un error
     */
    private static ClienteJLRM leerClienteDesdeBD(int idCliente) {
        String nombre = ClientePersistenciaJLRM.leerCliente(idCliente, "nombre");
        // Si no hay nombre, el cliente no existe. Salimos del método
        if (nombre == null) {
            return null;
        }
        String apellidos = ClientePersistenciaJLRM.leerCliente(idCliente, "apellidos");
        String email = ClientePersistenciaJLRM.leerCliente(idCliente, "email");
        String dni = ClientePersistenciaJLRM.leerCliente(idCliente, "dni");
        String clave = ClientePersistenciaJLRM.leerCliente(idCliente, "clave");

        return new ClienteJLRM(idCliente, nombre, apellidos, email, dni, clave);
    }

    /**
     * Guarda un cliente en la base de datos, y muestra si ha ido bien o mal. Pero en este programa no usamos ese id
     * para nada, por lo que no lo seteo
     *
     * @param cliente el cliente que se quiere guardar (todavía sin id)
     * @return el id del cliente nuevo, o -1 si no se ha podido guardar
     */
    private static int registrarCliente(ClienteJLRM cliente) {
        int id = ClientePersistenciaJLRM.crearCliente(cliente.getNombre(), cliente.getApellidos(),
                cliente.getEmail(), cliente.getDni(), cliente.getClave());
        if (id == -1) {
            vista.mostrarError("No se pudo crear el cliente " + cliente.getNombre());
        } else {
            vista.mostrarMensaje("Cliente " + cliente.getNombre() + " creado con éxito (ID: " + id + ")");
        }
        return id;
    }

    /**
     * Crea los tres clientes de prueba y los guarda en la base de datos.
     *
     * @return un array con los ids de los tres clientes, en el orden en que se crearon
     */
    private static int[] crearClientes() {
        ClienteJLRM cliente1 = new ClienteJLRM("J. Leo", "Ruiz M.", "leoruizsecond@ggmail.com", "12345678Z", "clave1");
        ClienteJLRM cliente2 = new ClienteJLRM("Dulcinea", "del Toboso", "dulci.toboso@email.com", "23456789D", "clave2");
        ClienteJLRM cliente3 = new ClienteJLRM("Alonso", "Quijano", "alonsoquijote@email.com", "34567890V", "clave3");

        int idCliente1 = registrarCliente(cliente1);
        int idCliente2 = registrarCliente(cliente2);
        int idCliente3 = registrarCliente(cliente3);

        int[] idsCreados = {idCliente1, idCliente2, idCliente3};
        return idsCreados;
    }

    /**
     * Cambia un campo de un cliente y muestra su valor antes y después del cambio,
     * leyéndolo de la base de datos para comprobar que se ha guardado de verdad.
     *
     * @param idCliente el id del cliente que se quiere cambiar
     * @param campo     el nombre de la columna que se quiere cambiar (por ejemplo, "email")
     * @param nuevoDato el valor nuevo para ese campo
     */
    private static void actualizarCampoCliente(int idCliente, String campo, String nuevoDato) {
        String nombre = ClientePersistenciaJLRM.leerCliente(idCliente, "nombre");
        vista.mostrarMensaje("Campo " + campo + " de " + nombre + " antes de actualizar: " + ClientePersistenciaJLRM.leerCliente(idCliente, campo));
        boolean actualizado = ClientePersistenciaJLRM.actualizarCliente(idCliente, campo, nuevoDato);
        if (actualizado) {
            vista.mostrarMensaje("Cliente con id " + idCliente + " actualizado correctamente");
        } else {
            vista.mostrarError("No se pudo actualizar el cliente con id " + idCliente);
        }
        vista.mostrarMensaje("Campo " + campo + " de " + nombre + " después de actualizar: " + ClientePersistenciaJLRM.leerCliente(idCliente, campo));
    }

    /**
     * Elimina un cliente de la base de datos y después comprueba
     * que de verdad ya no existe.
     *
     * @param idCliente el id del cliente que se quiere eliminar
     */
    private static void eliminarClienteYComprobar(int idCliente) {
        boolean eliminado = ClientePersistenciaJLRM.eliminarCliente(idCliente);
        if (eliminado) {
            vista.mostrarMensaje("Cliente con id " + idCliente + " eliminado correctamente");
        } else {
            vista.mostrarError("No se pudo eliminar el cliente con id " + idCliente);
        }

        // Comprobación: el cliente eliminado ya no debe existir en la base de datos
        if (leerClienteDesdeBD(idCliente) == null) {
            vista.mostrarMensaje("Comprobación: el cliente con id " + idCliente + " ya no existe en la base de datos");
        } else {
            vista.mostrarError("Comprobación: el cliente con id " + idCliente + " sigue existiendo");
        }

    }

}
