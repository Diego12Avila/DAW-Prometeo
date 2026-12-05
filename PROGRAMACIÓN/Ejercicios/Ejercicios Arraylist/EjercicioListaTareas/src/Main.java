import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> listaTareas = new ArrayList<>();
        listaTareas.add("Estudiar Java");
        listaTareas.add("Hacer la compra");
        listaTareas.add("Practicar tareas");
        listaTareas.add("Leer");

        System.out.println("Lista de tareas:");

        int contador = 1;
        for (String tarea : listaTareas) {
            System.out.println(contador + ". " + tarea);
            contador++;
        }
        listaTareas.forEach();
        System.out.println();
        System.out.println("Eliminando: " + listaTareas.get(1));
        listaTareas.remove(1);

        contador = 1;
        for (String tarea : listaTareas) {
            System.out.println(contador + ". " + tarea);
            contador++;

        }
    }
}
