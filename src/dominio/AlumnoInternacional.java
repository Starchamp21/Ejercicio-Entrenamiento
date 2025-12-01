package dominio;

public class AlumnoInternacional extends Alumno {
    String pais;

    public AlumnoInternacional(String nombre, String apellidos, String direccion, int creditos, String pais) {
        super(nombre, apellidos, direccion, creditos);
        this.pais = pais;
    }
    
    public AlumnoInternacional() {
        nombre = "";
        apellidos = "";
        direccion = ""; 
        creditos = 0;
        pais = "";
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

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String toString() {
        return "Nombre: " + nombre + "\nApellidos: " + apellidos + "\nDirección: " + direccion + "\nNúmero de créditos: " + creditos + "\nPaís: " + pais;
    }
}