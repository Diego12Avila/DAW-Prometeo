import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> agenda = new HashMap<>();
        System.out.println("Agenda creada correctamente");

        agenda.put("Ana", "600111222");
        agenda.put("Luis", "600333444");
        agenda.put("María", "600555666");

        System.out.println("Contactos añadidos con éxito");

        try (Scanner lector = new Scanner(System.in)){
            System.out.println("Nombre a buscar");
            String nombreBuscado = lector.nextLine();

            if (agenda.containsKey(nombreBuscado)){
                System.out.println("Telefono de " + nombreBuscado + ": " + agenda.get(nombreBuscado));
            } else {
                System.out.println("No se ha encontrado el contacto " + nombreBuscado + "." );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
