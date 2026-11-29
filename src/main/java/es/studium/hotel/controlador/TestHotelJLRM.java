package es.studium.hotel.controlador;

import es.studium.hotel.modelo.ClienteJLRM;
import es.studium.hotel.modelo.ClientePersistenciaJLRM;
import es.studium.hotel.vista.VistaConsola;

public class TestHotelJLRM {
    static void main() {
        VistaConsola vista = new VistaConsola();

        vista.mostrarTitulo("Creación de clientes");

        ClienteJLRM cliente1 = new ClienteJLRM("Jose Leo", "Ruiz Moreno", "leoruizsecond@ggmail.com", "12345678Z", "clave1");
        ClienteJLRM cliente2 = new ClienteJLRM("Dulcinea", "del Toboso", "dulci.toboso@email.com", "23456789D", "clave2");
        ClienteJLRM cliente3 = new ClienteJLRM("Alonso", "Quijano", "alonsoquijote@email.com", "34567890V", "clave3");

        int idCliente1 = ClientePersistenciaJLRM.crearCliente(cliente1.getNombre(), cliente1.getApellidos(),
                cliente1.getEmail(), cliente1.getDni(), cliente1.getClave());
        if (idCliente1 == -1) {
            vista.mostrarError("No se pudo crear el cliente " + cliente1.getNombre());
        } else {
            cliente1.setIdCliente(idCliente1);
            vista.mostrarMensaje("Cliente " + cliente1.getNombre() + " creado con id " + idCliente1);
        }

        int idCliente2 = ClientePersistenciaJLRM.crearCliente(cliente2.getNombre(), cliente2.getApellidos(),
                cliente2.getEmail(), cliente2.getDni(), cliente2.getClave());
        if (idCliente2 == -1) {
            vista.mostrarError("No se pudo crear el cliente " + cliente2.getNombre());
        } else {
            cliente2.setIdCliente(idCliente2);
            vista.mostrarMensaje("Cliente " + cliente2.getNombre() + " creado con id " + idCliente2);
        }

        int idCliente3 = ClientePersistenciaJLRM.crearCliente(cliente3.getNombre(), cliente3.getApellidos(),
                cliente3.getEmail(), cliente3.getDni(), cliente3.getClave());
        if (idCliente3 == -1) {
            vista.mostrarError("No se pudo crear el cliente " + cliente3.getNombre());
        } else {
            cliente3.setIdCliente(idCliente3);
            vista.mostrarMensaje("Cliente " + cliente3.getNombre() + " creado con id " + idCliente3);
        }

        vista.mostrarTitulo("Clientes guardados en la base de datos");

        int[] ids = {idCliente1, idCliente2, idCliente3};
        for (int id : ids) {
            ClienteJLRM clienteLeido = leerClienteDesdeBD(id);
            if (clienteLeido == null) {
                vista.mostrarError("No se encontró el cliente con id " + id);
            } else {
                vista.mostrarCliente(clienteLeido);
            }
        }

        vista.mostrarTitulo("Actualización de cliente");

        String campoActualizar = "email";
        String nuevoEmail = "dulcinea.nuevo@email.com";

        vista.mostrarMensaje("Email de " + cliente2.getNombre() + " antes de actualizar: "
                + ClientePersistenciaJLRM.leerCliente(idCliente2, campoActualizar));

        boolean actualizado = ClientePersistenciaJLRM.actualizarCliente(idCliente2, campoActualizar, nuevoEmail);
        if (actualizado) {
            vista.mostrarMensaje("Cliente con id " + idCliente2 + " actualizado correctamente");
        } else {
            vista.mostrarError("No se pudo actualizar el cliente con id " + idCliente2);
        }

        vista.mostrarMensaje("Email de " + cliente2.getNombre() + " después de actualizar: "
                + ClientePersistenciaJLRM.leerCliente(idCliente2, campoActualizar));


        vista.mostrarTitulo("Eliminación de cliente");

        boolean eliminado = ClientePersistenciaJLRM.eliminarCliente(idCliente3);
        if (eliminado) {
            vista.mostrarMensaje("Cliente con id " + idCliente3 + " eliminado correctamente");
        } else {
            vista.mostrarError("No se pudo eliminar el cliente con id " + idCliente3);
        }

// Comprobación: el cliente eliminado ya no debe existir en la base de datos
        if (leerClienteDesdeBD(idCliente3) == null) {
            vista.mostrarMensaje("Comprobación: el cliente con id " + idCliente3 + " ya no existe en la base de datos");
        } else {
            vista.mostrarError("Comprobación: el cliente con id " + idCliente3 + " sigue existiendo");
        }

        vista.mostrarTitulo("Estado final de la base de datos");

        int[] idsFinales = {idCliente1, idCliente2};
        for (int id : idsFinales) {
            ClienteJLRM clienteLeido = leerClienteDesdeBD(id);
            if (clienteLeido == null) {
                vista.mostrarError("No se encontró el cliente con id " + id);
            } else {
                vista.mostrarCliente(clienteLeido);
            }
        }

        vista.mostrarTitulo("Fin del programa");
    }

    private static ClienteJLRM leerClienteDesdeBD(int idCliente) {
        String nombre = ClientePersistenciaJLRM.leerCliente(idCliente, "nombre");
        if (nombre == null) {
            return null;
        }
        String apellidos = ClientePersistenciaJLRM.leerCliente(idCliente, "apellidos");
        String email = ClientePersistenciaJLRM.leerCliente(idCliente, "email");
        String dni = ClientePersistenciaJLRM.leerCliente(idCliente, "dni");
        String clave = ClientePersistenciaJLRM.leerCliente(idCliente, "clave");

        return new ClienteJLRM(idCliente, nombre, apellidos, email, dni, clave);
    }


}
