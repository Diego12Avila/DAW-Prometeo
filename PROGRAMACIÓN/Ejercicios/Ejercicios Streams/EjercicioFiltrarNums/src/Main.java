import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> listaNumeros = new ArrayList<>(Arrays.asList(3, 8, 12, 5, 7, 10, 2));


        System.out.println("Numeros originales :" + listaNumeros);

        List<Integer> numerosPares = listaNumeros.stream().filter(item -> item % 2 == 0).collect(Collectors.toList());

        System.out.println("Numeros pares : " + numerosPares);


    }
}
