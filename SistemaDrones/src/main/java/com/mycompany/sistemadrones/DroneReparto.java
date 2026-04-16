package com.mycompany.sistemadrones;

import java.util.LinkedList;
import java.util.List;

public class DroneReparto extends Drone {

    private double capacidadCarga;
    private List<String> paquetes;
    List<Objeto> objetosEnElArea;
    List<Paquete> junta;
    private static Mapa mapa = new Mapa(); // Ahora mapa es estático

    public DroneReparto(int id, String modelo, double capacidadCarga, Ubicacion ubicacion, List<Objeto> objetosEnElArea) {
        super(id, modelo, ubicacion, objetosEnElArea);
        this.capacidadCarga = capacidadCarga;
        this.paquetes = new LinkedList<>();
        this.objetosEnElArea = objetosEnElArea;
        this.junta = new LinkedList<>();
    }

    @Override
    public void realizarMision() {
        System.out.println("Mision : Repartir paquetes");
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
                System.out.println("Drone de reparto cargando paquetes...");
                juntar(objetosEnElArea);
                System.out.println("La cantidad de paquetes entregados es de " + junta.size());
                System.out.println("Preparando para ir a llevar el paquete");
                entregar(objetosEnElArea);
                estado = Estado.EN_MISION;
                volverBase();
            }

        }
    }

    @Override
    public void informacion() {
        System.out.println("Drone de Reparto");

        super.informacion();
        System.out.println("La capacidad de carga es de " + capacidadCarga);
    }

    public boolean objetivo() {
        Ubicacion objetivo = null;

        for (Objeto objeto : objetosEnElArea) {
            if (objeto instanceof Paquete) {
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
            System.out.println("No se encontró ningun paquete en el área");
            return false;
        }
    }

    public void entregar(List<Objeto> objetosEnElArea) {
        Ubicacion entrega = new Ubicacion(8, 6, 1);
        moverA(entrega.getX(), entrega.getY(), entrega.getZ());

        Paquete paquete = new Paquete("paquete", entrega);
        junta.remove(0);
        mapa.agregarObjeto(paquete, entrega);
        System.out.println("Se entrego el paquete");
    }

    public void juntar(List<Objeto> objetosEnElArea) {
        for (Objeto objeto : objetosEnElArea) {
            if (objeto instanceof Paquete) {
                Paquete paquete = (Paquete) objeto;
                if (ubicacionActual.equals(paquete.getUbicacion())) {
                    junta.add(paquete);
                    
                    mapa.eliminarObjeto(paquete.getUbicacion());
                }
            }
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
