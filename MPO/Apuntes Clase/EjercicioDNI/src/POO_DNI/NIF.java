package POO_DNI;

import java.util.Scanner;

public class NIF {
    private int numero;
    private char letra;

    public NIF (){}

    public NIF (int numero){
        this.numero=numero;
        letra = calcularLetra();
    }

    private char calcularLetra(){
        char [] letra = {'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','K','E'};
        return letra[numero%23];
    }

    public void leer (){
        Scanner lector= new Scanner(System.in);
        do {
            System.out.println("Introduzca DNI");
            numero = lector.nextInt();
        } while (numero <=0);
            letra = calcularLetra();
    }
    @Override
    public String toString(){
        return numero + " - " + letra;
    }
}
