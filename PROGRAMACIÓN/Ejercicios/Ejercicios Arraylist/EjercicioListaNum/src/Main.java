import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner lector = new Scanner(System.in);
            System.out.println("Intoduce 5 numeros enteros");
            ArrayList<Integer> nums = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                System.out.println("Introduce el número " + i + ": ");
                int num = lector.nextInt();
                nums.add(num);
            }
            System.out.println();

            System.out.println("Numeros: " + nums);

            int suma = nums.stream().mapToInt(n -> n).sum();
            System.out.println("Suma :" + suma);

            int mayor = nums.stream().max(Integer::compareTo).get();
            System.out.println("Numero Mayor :" + mayor);

            System.out.println("Numero a buscar");
            int buscar = lector.nextInt();

            if (nums.contains(buscar)) {
                System.out.println("El numero " + buscar + " esta en la lista");
            } else {
                System.out.println("El numero " + buscar +" no esta en la lista");
            }
            lector.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
