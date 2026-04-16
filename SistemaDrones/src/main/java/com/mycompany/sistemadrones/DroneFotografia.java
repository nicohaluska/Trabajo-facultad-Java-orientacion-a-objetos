package com.mycompany.sistemadrones;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class DroneFotografia extends Drone {

    private double resolucionCamara;
    private List<String> fotos;
    Ubicacion ubiDroneFoto;
    List<Objeto> objetosEnElArea;

    public DroneFotografia(int id, String modelo, double resolucionCamara, Ubicacion ubicacion, List<Objeto> objetosEnElArea) {
        super(id, modelo, ubicacion, objetosEnElArea);
        this.ubiDroneFoto = ubicacion;
        this.resolucionCamara = resolucionCamara;
        this.fotos = new LinkedList<>();
        this.objetosEnElArea = objetosEnElArea;
    }

    @Override
    public void realizarMision() {
        System.out.println("Mision : Sacar fotos");
    }

    @Override
    public void ejecutarMision() {
        encender();
        objetivo();
        if (estado == Estado.ENCENDIDO) {
            System.out.println(getEstado());
            iniciarMision();
            if (estado == Estado.EN_MISION) {
                System.out.println(getEstado());
                if (recibirDanio() == true) {
                    vida -= 10;
                    if (vida > 0) {
                        estado = Estado.EN_MISION;
                    }
                } else {
                    System.out.println("No recibiste danio");
                }
                fotos.add("Foto");
                System.out.println("Drone de fotografia tomando fotos...");
                System.out.println("La cantidad de fotos que hay es de " + fotos.size());
                volverBase();

            }
        }
    }

    @Override
    public void informacion() {
        System.out.println("Drone de Fotografia");
        super.informacion();
        System.out.println("Resolucion de la camara: " + resolucionCamara);
    }

    public boolean objetivo() {
        Ubicacion objetivo = new Ubicacion(104, 41, 10);
        System.out.println("el objetivo esta en " + objetivo.x + ", " + objetivo.y + ", " + objetivo.z);
        System.out.println("la distancia entre la base y nuestra objetivo es de " + calcularDistancia(objetivo, ubicacionActual));
        return moverA(objetivo.getX(), objetivo.getY(), objetivo.getZ());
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
