import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        char[] letra = {'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','K','E'};
        int num, calculo;


        System.out.println("Introduzca el numero de DNI");


        num = lector.nextInt();

        calculo = num %23;

        System.out.println(letra[calculo]);

    }
}
