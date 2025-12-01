package instancias;

import dominio.*;
import java.util.ArrayList;

public class Instancia {

    public static void main(String[] args) {

        ArrayList<Persona> lista = new ArrayList<>();

        // Creo instancias correctas.
        Persona p1 = new Persona("Álvaro", "De Felipe", "C/ Mayor 5");
        Profesor prof1 = new Profesor("Paloma", "Centenera", "C/ Sol 10", "Programación I");
        Alumno a1 = new Alumno("Sebastián", "Barrow", "Av. Sur 20", 75);
        AlumnoInternacional ai1 = new AlumnoInternacional("Paul", "Dupont", "Rue Paris 3", 48, "Francia");

        // Las añado al ArrayList.
        lista.add(p1);
        lista.add(prof1);
        lista.add(a1);
        lista.add(ai1);

        // Muestro la información.
        for (Persona persona : lista) {
            System.out.println("Nombre: " + persona.getNombre());
            System.out.println("Información completa:");
            System.out.println(persona.toString());

            // Muestro la clase del objeto y del nombre.
            System.out.println("Clase del objeto: " + persona.getClass().getName());

            // Muestro su superclase (Clase padre).
            System.out.println("Superclase: " + persona.getClass().getSuperclass().getName());

            System.out.println("-----------------------");
        }
    }
}