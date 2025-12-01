package dominio;

public class Profesor extends Persona {
    String materia;

    public Profesor(String nombre, String apellidos, String direccion, String materia) {
        super(nombre, apellidos, direccion);
        this.materia = materia;
    }

    public Profesor() {
        nombre = "";
        apellidos = "";
        direccion = ""; 
        materia = "";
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

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String toString() {
        return "Nombre: " + nombre + "\nApellidos: " + apellidos + "\nDirección: " + direccion + "\nMateria: " + materia;
    }
}