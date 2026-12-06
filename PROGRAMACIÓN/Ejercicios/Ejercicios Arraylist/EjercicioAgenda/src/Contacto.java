import java.util.ArrayList;

public class Contacto {

    String nombre, telefono;


    public void contacto() {
    }

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " - " + telefono;
    }

    public static Contacto buscar(ArrayList<Contacto> lista, String nombreBuscado) {
        for (Contacto item : lista) {
            if (item.getNombre().equalsIgnoreCase(nombreBuscado)) {
                return item;
            }
        }
        return null;
    }
}
