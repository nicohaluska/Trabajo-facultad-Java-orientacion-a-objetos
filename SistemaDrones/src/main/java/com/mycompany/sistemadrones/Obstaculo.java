package com.mycompany.sistemadrones;

public class Obstaculo extends Objeto {

    private String nombre;
    private Ubicacion ubicacion;

    public Obstaculo(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
        this.nombre = nombre;
        this.ubicacion = ubicacion;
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
}
