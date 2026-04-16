package com.mycompany.sistemadrones;

import com.mycompany.sistemadrones.Mapa;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DroneRescate extends Drone {

    int capacidadPasajeros;
    List<Objeto> objetosEnElArea;
    List<Persona> rescata;
    private static Mapa mapa = new Mapa(); // Ahora mapa es estático

    public DroneRescate(int id, String modelo, int capacidadPasajeros, Ubicacion ubicacion, List<Objeto> objetosEnElArea) {
        super(id, modelo, ubicacion, objetosEnElArea);
        this.capacidadPasajeros = capacidadPasajeros;
        this.objetosEnElArea = objetosEnElArea;
        this.rescata = new LinkedList<>();
    }

    @Override
    public void realizarMision() {
        System.out.println("Mision : Rescatar personas");
    }

    @Override
    public void ejecutarMision() {
        encender();
        objetivo();
        if (estado == Estado.ENCENDIDO) {
            iniciarMision();
            if (estado == Estado.EN_MISION) {
                if (recibirDanio() == true) {
                    vida -= 10;
                    if (vida > 0) {
                        estado = Estado.EN_MISION;
                    }
                } else {
                    System.out.println("No recibiste danio");
                }

                System.out.println("Drone de rescate rescatando personas...");
                rescatar(objetosEnElArea);
                System.out.println("La cantidad de personas que rescato fue de " + rescata.size());
                volverBase();
            }
        }

    }

    public void rescatar(List<Objeto> objetosEnElArea) {
        for (Objeto objeto : objetosEnElArea) {

            if (objeto instanceof Persona) {
                Persona persona = (Persona) objeto;
                if (ubicacionActual.equals(persona.getUbicacion())) {
                    //System.out.println("rescate ACAAA");
                    rescata.add(persona);
                    mapa.eliminarObjeto(persona.getUbicacion());
                }
            }
        }
    }

    @Override
    public void informacion() {

        System.out.println("Drone de rescate");
        super.informacion();
        System.out.println("Capacidad de pasajeros: " + capacidadPasajeros);
    }

    public boolean objetivo() {
        Ubicacion objetivo = null;

        for (Objeto objeto : objetosEnElArea) {
            if (objeto instanceof Persona) {
                objetivo = objeto.getUbicacion();
                break;
            }
        }

        if (objetivo != null) {
            System.out.println("El objetivo está en " + objetivo.getX() + ", " + objetivo.getY() + ", " + objetivo.getZ());
            System.out.println("La distancia entre la base y nuestro objetivo es de " + calcularDistancia(objetivo, ubicacionActual));
            if (moverA(objetivo.getX(), objetivo.getY(), objetivo.getZ())) {
                return true;
            } else {
                System.out.println("El drone se cayó en el proceso del movimiento");
                return false;
            }
        } else {
            System.out.println("No se encontró una Persona en el área");
            return false;
        }
    }

    @Override
    public void detectar(int x, int y, int z) {
    }

    @Override
    public void choco(List<Objeto> objetosEnElArea) {
        for (Objeto objeto : objetosEnElArea) {
            if ((ubicacionActual).equals(objeto.getUbicacion())) {
                evitarChoque(objetosEnElArea);
            }

        }
    }

    @Override
    public void evitarChoque(List<Objeto> objetosEnElArea) {

        Ubicacion siguienteUbicacion = new Ubicacion(ubicacionActual.getX() + 1, ubicacionActual.getY() + 1, ubicacionActual.getZ() + 1);
        for (Objeto objeto : objetosEnElArea) {
            if (siguienteUbicacion.equals(objeto.getUbicacion())) {
                System.out.println("Choque detectado con: " + objeto.getNombre());

                System.out.println("evitamos el objeto");
                if (!moverA(siguienteUbicacion.getX(), siguienteUbicacion.getY() + 1, siguienteUbicacion.getZ())) {
                    if (!moverA(siguienteUbicacion.getX(), siguienteUbicacion.getY(), siguienteUbicacion.getZ() + 1)) {
                        moverA(siguienteUbicacion.getX() - 1, siguienteUbicacion.getY(), siguienteUbicacion.getZ());
                    }
                }
                break;
            }
        }
    }
}
