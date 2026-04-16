package com.mycompany.sistemadrones;

public abstract class Objeto {
    private String nombre;
    private Ubicacion ubicacion;
    
    
    
    

    public Objeto(String nombre, Ubicacion ubicacion) {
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
