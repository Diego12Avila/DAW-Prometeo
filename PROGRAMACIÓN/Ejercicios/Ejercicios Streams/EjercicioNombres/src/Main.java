import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>(Arrays.asList("Ana", "Carlos", "Maria", "Luis", "Elena"));

        System.out.println("Nombres originales : " + nombres);

        String resultado = nombres.stream().filter(nombre -> nombre.length() > 4).map(String::toUpperCase).sorted().collect(Collectors.joining(" , "));

        System.out.println("Nombres seleccionados:" + resultado);

    }
}
