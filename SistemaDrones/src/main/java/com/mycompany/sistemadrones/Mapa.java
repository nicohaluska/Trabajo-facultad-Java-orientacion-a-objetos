package com.mycompany.sistemadrones;

import java.util.HashMap;
import java.util.Map;

public class Mapa {

    private static HashMap<Ubicacion, Objeto> mapa = new HashMap<>();

    public Mapa() {
        mapa = new HashMap<>();
    }

    public static void agregarObjeto(Objeto objeto, Ubicacion ubicacion) {
        if (!existeObjeto(ubicacion)) {
            objeto.setUbicacion(ubicacion); // Establecer la ubicación del objeto
            mapa.put(ubicacion, objeto);
        } else {
            System.out.println(objeto.getNombre());
            System.out.println("Error: Ya hay un objeto en esa ubicacion.");
        }
    }

    public static boolean existeObjeto(Ubicacion ubicacion) {
        return mapa.containsKey(ubicacion);
    }

    public void moverObjeto(Objeto objeto, Ubicacion nuevaUbicacion) {
        if (existeObjeto(objeto.getUbicacion())) {
            mapa.remove(objeto.getUbicacion());
            agregarObjeto(objeto, nuevaUbicacion);
        } else {
            System.out.println("Error: El objeto no existe en el mapa.");
        }
    }

    public Objeto obtenerObjeto(Ubicacion ubicacion) {
        return mapa.get(ubicacion);
    }

    public void eliminarObjeto(Ubicacion ubicacion) {
        Objeto objeto = mapa.get(ubicacion);
        if (objeto != null) {
            mapa.remove(ubicacion);
            //System.out.println("Objeto " + objeto.getNombre() + " eliminado del mapa.");
        } else {
            //System.out.println("Error: No hay objeto en la ubicación especificada para eliminar.");
        }
    }

    public static void mostrarMapa() {
        for (Map.Entry<Ubicacion, Objeto> entry : mapa.entrySet()) {
            System.out.println("Ubicacion: " + entry.getKey() + " - Objeto: " + entry.getValue().getNombre());
        }
    }
}
