import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        ArrayList<producto> productos = new ArrayList<>();

        productos.add(new producto("Cuaderno", 20, 10));
        productos.add(new producto("Boligrafo", 4.5, 3));
        productos.add(new producto("Mochila", 50, 2));

        System.out.println("Inventario:");

        double valorInventario = 0;

        for (producto item : productos) {
            double valorStock = item.calcularStock();
            valorInventario += valorStock;

            System.out.println(item.getNombre() + " - " + item.getPrecio() +
                    " € - Cantidad: " + item.getCantidad() + "- Valor:" + valorStock + "€");
        }
        System.out.println();
        System.out.println("Valor total del inventario: " + valorInventario + "€");

        System.out.println("Productos con menos de 5 unidades: ");
        boolean primerElemento = true;

        for (producto item : productos) {
            if (item.getCantidad() < 5) {
                if (!primerElemento) {;
                }
                System.out.println(item.getNombre());
                primerElemento = false;
            }
        }


    }
}
