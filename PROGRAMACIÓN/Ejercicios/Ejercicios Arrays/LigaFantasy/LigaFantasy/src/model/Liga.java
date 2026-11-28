package model;

public class Liga {

    private String nombre;
    int posicion;
    boolean ascenso, descenso;


    public Liga (){}


    public Liga( String nombre) {
    }









    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public boolean isAscenso() {
        return ascenso;
    }

    public void setAscenso(boolean ascenso) {
        this.ascenso = ascenso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isDescenso() {
        return descenso;
    }

    public void setDescenso(boolean descenso) {
        this.descenso = descenso;
    }
}
