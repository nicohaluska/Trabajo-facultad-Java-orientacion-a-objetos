package com.mycompany.sistemadrones;

public class Bases extends Objeto {

    private String nombre;
    private Ubicacion ubicacion;
    boolean buena;

    public Bases(String nombre, Ubicacion ubicacion, boolean buena) {
        super(nombre, ubicacion);
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.buena = buena;
    }

    public String getNombre() {
        return nombre;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean getBuena() {
        return buena;
    }
}
