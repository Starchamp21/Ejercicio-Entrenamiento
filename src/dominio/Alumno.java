package dominio;

public class Alumno extends Persona {
    int creditos;

    public Alumno(String nombre, String apellidos, String direccion, int creditos) {
        super(nombre, apellidos, direccion);
        this.creditos = creditos;
    }
    
    public Alumno() {
        nombre = "";
        apellidos = "";
        direccion = ""; 
        creditos = 0;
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

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String toString() {
        return "Nombre: " + nombre + "\nApellidos: " + apellidos + "\nDirección: " + direccion + "\nNúmero de créditos: " + creditos;
    }
}