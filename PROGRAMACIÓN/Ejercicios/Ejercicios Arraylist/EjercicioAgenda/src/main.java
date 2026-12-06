import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        ArrayList<Contacto>  contactos = new ArrayList<>();

        contactos.add(new Contacto("Jose","684123678"));
        contactos.add(new Contacto("Ana","6848975378"));
        contactos.add(new Contacto("Luis","6877875378"));

        System.out.println("Contactos: ");
        for(Contacto item : contactos){
            System.out.println(item);
        }
        System.out.println();
       try (Scanner lector = new Scanner (System.in)){
           System.out.println("Nombre a buscar:");

           String nombreBuscado = lector.nextLine();

           Contacto contactoEncontrado = Contacto.buscar(contactos,nombreBuscado);

           if (contactoEncontrado != null) {
               System.out.println("Contacto encontrado: " + contactoEncontrado);
           } else{
               System.out.println("El contacto \"" + nombreBuscado + "\" no existe." );
           }
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
}


