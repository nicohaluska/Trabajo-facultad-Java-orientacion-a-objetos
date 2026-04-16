package com.mycompany.sistemadrones;

public class Misil extends Objeto {

    private String nombre;
    private Ubicacion ubicacionActual;
    private int cantMisiles;
    private int poder;

    public Misil(String nombre, Ubicacion ubicacionActual, int cantMisiles, int poder) {
        super(nombre, ubicacionActual);
        this.nombre = nombre;
        this.ubicacionActual = ubicacionActual;
        this.cantMisiles = cantMisiles;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public Ubicacion getUbicacionActual() {
        return ubicacionActual;
    }

    public int getCantMisiles() {
        return cantMisiles;
    }

    public void decrementarMisil() {
        if (cantMisiles > 0) {
            cantMisiles--;
        }
    }

    public boolean tieneMisiles() {
        return cantMisiles > 0;
    }

    public int getPoder() {
        return poder;
    }
}
