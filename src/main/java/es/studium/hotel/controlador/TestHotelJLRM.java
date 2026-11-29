package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.modelo.ClientePersistenciaJLRM;
import es.studium.hotel.vista.VistaConsola;

/** Controlador y punto de arranque: prueba el CRUD de clientes paso a paso. */
public class TestHotelJLRM {

    // Una sola vista, compartida por todos los métodos
    static VistaConsola vista = new VistaConsola();

    /** Se lee como un índice: un bloque por etapa. */
    static void main() {

        vista.mostrarTitulo("Creación de clientes");
        int[] idsCreados = crearClientes();
        int idCliente1 = idsCreados[0];
        int idCliente2 = idsCreados[1];
        int idCliente3 = idsCreados[2];

        vista.mostrarTitulo("Clientes guardados en la base de datos");
        mostrarClientes(idsCreados);

        vista.pausarPrograma();

        vista.mostrarTitulo("Actualización de cliente");
        String campoActualizar = "email";
        String nuevoEmail = "dulcinea.nuevo@email.com";
        actualizarCampoCliente(idCliente2, campoActualizar, nuevoEmail);

        vista.pausarPrograma();

        vista.mostrarTitulo("Eliminación de cliente");
        int idClienteAEliminar = idCliente3;
        eliminarClienteYComprobar(idClienteAEliminar);

        vista.mostrarTitulo("Estado final de la base de datos");
        int[] idsFinales = {idCliente1, idCliente2};
        mostrarClientes(idsFinales);

        vista.mostrarTitulo("Fin del programa");
    }

    /** Lee de la BD y muestra los clientes indicados. */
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
     * Junta en un ClienteJLRM todos los campos leídos de la BD.
     * @return el cliente, o null si no existe
     */
    private static ClienteJLRM leerClienteDesdeBD(int idCliente) {
        String nombre = ClientePersistenciaJLRM.leerCliente(idCliente, "nombre");
        // Sin nombre = el cliente no existe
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
     * Guarda el cliente en la BD y muestra el resultado.
     * No se le pone el id al objeto: aquí no se usa.
     * @return el id nuevo, o -1 si falla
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
     * Crea y guarda los 3 clientes de prueba.
     * @return sus ids, en orden
     */
    private static int[] crearClientes() {
        ClienteJLRM cliente1 = new ClienteJLRM("J. Leo", "Ruiz M.", "leoruizsecond@ggmail.com",
                "12345678Z", "clave1");
        ClienteJLRM cliente2 = new ClienteJLRM("Dulcinea", "del Toboso", "dulci.toboso@email.com",
                "23456789D", "clave2");
        ClienteJLRM cliente3 = new ClienteJLRM("Alonso", "Quijano", "alonsoquijote@email.com",
                "34567890V", "clave3");

        int idCliente1 = registrarCliente(cliente1);
        int idCliente2 = registrarCliente(cliente2);
        int idCliente3 = registrarCliente(cliente3);

        int[] idsCreados = {idCliente1, idCliente2, idCliente3};
        return idsCreados;
    }

    /** Cambia un campo y muestra su valor antes y después (leído de la BD). */
    private static void actualizarCampoCliente(int idCliente, String campo, String nuevoDato) {
        String nombre = ClientePersistenciaJLRM.leerCliente(idCliente, "nombre");
        vista.mostrarMensaje("Campo " + campo + " de " + nombre + " antes de actualizar: "
                + ClientePersistenciaJLRM.leerCliente(idCliente, campo));
        boolean actualizado = ClientePersistenciaJLRM.actualizarCliente(idCliente, campo, nuevoDato);
        if (actualizado) {
            vista.mostrarMensaje("Cliente con id " + idCliente + " actualizado correctamente");
        } else {
            vista.mostrarError("No se pudo actualizar el cliente con id " + idCliente);
        }
        vista.mostrarMensaje("Campo " + campo + " de " + nombre + " después de actualizar: "
                + ClientePersistenciaJLRM.leerCliente(idCliente, campo));
    }

    /** Borra el cliente y comprueba en la BD que ya no está. */
    private static void eliminarClienteYComprobar(int idCliente) {
        boolean eliminado = ClientePersistenciaJLRM.eliminarCliente(idCliente);
        if (eliminado) {
            vista.mostrarMensaje("Cliente con id " + idCliente + " eliminado correctamente");
        } else {
            vista.mostrarError("No se pudo eliminar el cliente con id " + idCliente);
        }

        // Comprobación en la BD
        if (leerClienteDesdeBD(idCliente) == null) {
            vista.mostrarMensaje("Comprobación: el cliente con id " + idCliente
                    + " ya no existe en la base de datos");
        } else {
            vista.mostrarError("Comprobación: el cliente con id " + idCliente + " sigue existiendo");
        }
    }
}
