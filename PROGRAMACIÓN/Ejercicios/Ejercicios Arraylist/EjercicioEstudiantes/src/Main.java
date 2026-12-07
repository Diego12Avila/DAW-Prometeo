import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();



        try (Scanner lector = new Scanner(System.in)) {
            int opcion;
            do {
                System.out.println("\n--- MENÚ ESTUDIANTES ---");
                System.out.println("1. Añadir estudiante");
                System.out.println("2. Mostrar todos los estudiantes");
                System.out.println("3. Buscar un estudiante por nombre y modificar su nota");
                System.out.println("4. Mostrar nota media y aprobados");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");

                opcion = lector.nextInt();

                switch (opcion) {
                    case 1 -> Estudiante.sumarEstudiante(listaEstudiantes, lector);
                    case 2 -> Estudiante.mostrarDatos(listaEstudiantes);
                    case 3 -> Estudiante.modificarNota(listaEstudiantes, lector);
                    case 4 -> Estudiante.mostrarEstadisticas(listaEstudiantes);
                    case 5 -> System.out.println("Programa finalizado");
                    default -> System.out.println("Opción no valida");
                }
            }
                while (opcion != 5) ;



        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
