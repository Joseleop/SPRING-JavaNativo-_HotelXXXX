package es.studium.hotel.modelo;

/** POJO con los datos de un cliente del hotel. */
public class ClienteJLRM {
    private int idCliente;
    private String nombre;
    private String apellidos;
    private String email;
    private String dni;
    private String clave;

    public ClienteJLRM(){}

    public ClienteJLRM(int id, String nombre, String apellidos, String email, String dni, String clave){
        this.idCliente = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.dni = dni;
        this.clave = clave;
    }

    /** Cliente nuevo: el id lo pondrá la BD (AUTO_INCREMENT). */
    public ClienteJLRM(String nombre, String apellidos, String email, String dni, String clave){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.dni = dni;
        this.clave = clave;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    @Override
    public String toString() {
        return "ClienteJLRM{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", dni='" + dni + '\'' +
                ", clave='" + clave + '\'' +
                '}';
    }
}
