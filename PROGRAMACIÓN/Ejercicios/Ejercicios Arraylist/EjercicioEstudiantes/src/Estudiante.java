import java.util.ArrayList;
import java.util.Scanner;

public class Estudiante {

    String nombre;
    double nota;

    public Estudiante() {
    }


    public Estudiante(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return nombre + " - " + nombre;
    }

    public static void sumarEstudiante(ArrayList<Estudiante> estudiantes, Scanner lector) {
        System.out.println("Nombre : ");
        String nombre = lector.nextLine();

        double nota;
        while (true) {
            System.out.println("Nota (entre 0 y 10) : ");
            nota = lector.nextDouble();

            if(nota >= 0 && nota <10 ){
                break;
            }
            System.out.println("Error : la nota debe estar entre 0 y 10");
        }
        estudiantes.add(new Estudiante(nombre,nota));
        System.out.println("Estudiante añadido");
    }

    public static void mostrarDatos(ArrayList<Estudiante> estudiantes) {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados");
            return;
        }
        System.out.println("\n--- Lista de Estudiantes ---");
        for (Estudiante item : estudiantes) {
            System.out.println(item);
        }
    }

    public static void modificarNota(ArrayList<Estudiante> estudiantes, Scanner lector) {
        if (estudiantes.isEmpty()) {
            System.out.println("La lista esta vacia");
            return;
        }
        System.out.println("Introduce el nombre del esudiante a buscar: ");
        String nombreBuscar = lector.nextLine();
        Estudiante encontrado = null;
        for (Estudiante item : estudiantes) {
            if (item.getNombre().equalsIgnoreCase(nombreBuscar)) {
                encontrado = item;
                break;
            }
        }
        if (encontrado != null) {
            System.out.println("Estudiante encontrado : " + encontrado);
            double nuevaNota;
            do {
                System.out.println("Introduce la nota neuva (entre 0 y 10).");
                nuevaNota = lector.nextDouble();

                if (nuevaNota < 0 || nuevaNota > 10) {
                    System.out.println("Error: La nota debe estar entre 0 y 10");
                }
            } while (nuevaNota > 0 || nuevaNota < 10);

            encontrado.setNota(nuevaNota);
            System.out.println("Nota actualizada con éxito");
        } else {
            System.out.println("Estudiante no registrado.");
        }
    }

    public static void mostrarEstadisticas(ArrayList<Estudiante> estudiantes) {
        if (estudiantes.isEmpty()) {
            System.out.println("La lista esta vacía, no hay estadisticas");
            return;
        }
        double sumaNotas = 0;
        int aprobados = 0;

        for (Estudiante item : estudiantes) {
            sumaNotas += item.getNota();
            if (item.getNota() >= 5) {
                aprobados++;
            }
        }
        double notaMedia = sumaNotas / estudiantes.size();
        System.out.println("\n--- Estadisticas ---");
        System.out.println("Nota media : " + notaMedia);
        System.out.println("Estudiantes aprobados : " + aprobados);
    }

}
