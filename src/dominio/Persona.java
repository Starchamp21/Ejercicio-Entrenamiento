package dominio;

public class Persona {
    String nombre;
    String apellidos;
    String direccion;

    public Persona(String nombre, String apellidos, String direccion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
    }

    public Persona() {
        nombre = "";
        apellidos = "";
        direccion = ""; 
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String toString() {
        return "Nombre: " + nombre + "\nApellidos: " + apellidos + "\nDirección: " + direccion;
    }
}