import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class cuadradoMagico {

    private int[][] matriz;
    private Random random;

    public cuadradoMagico() {
        matriz = new int[3][3];
        random = new Random();
    }

    public void generarAleatorio() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = (int) (Math.random()*10)+1;
            }
        }
    }

    public void boolean buscar repetido (int item){

    }

    public boolean esMagico() {
        int sumaRef = 0;
        for (int j = 0; j < matriz.length; j++) {
            sumaRef += matriz[0][j];
        }
        for (int i = 0; i < matriz.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < matriz.length; j++) {
                sumaFila += matriz[i][j];
            }
            if (sumaFila != sumaRef)
                return false;
        }
        for (int j = 0; j < matriz.length; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < matriz[j].length; i++) {
                sumaColumna += matriz[j][i];
            }
            if (sumaColumna != sumaRef)
                return false;
        }
        int diagonal1 = 0;
        for (int i = 0; i < matriz.length; i++) {
            diagonal1 += matriz[i][i];
        }
        if (diagonal1 != sumaRef)
            return false;
        int diagonal2 = 0;
        for (int i = 0; i < matriz.length; i++) {
            diagonal2 += matriz[i][matriz.length-1 - i];
        }
        if (diagonal2 != sumaRef)
            return false;
        return true;
    }

    public void mostrar() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.printf("%5d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}



