package com.mycompany.sistemadrones;

import com.sun.source.tree.BreakTree;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public abstract class Drone extends Objeto {

    private static Mapa mapa = new Mapa(); // Ahora mapa es estático
    int id;
    String modelo;
    double bateria;
    Ubicacion ubicacionActual;
    Estado estado;
    double vida;
    List<Objeto> objetosEnElArea;

    public Drone(int id, String modelo, Ubicacion ubicacion, List<Objeto> objetosEnElArea) {
        super(modelo, ubicacion);
        this.ubicacionActual = ubicacion;
        this.id = id;
        this.modelo = modelo;
        this.bateria = 100;
        this.estado = Estado.APAGADO;
        this.vida = 100;
        this.objetosEnElArea = objetosEnElArea;
    }

    public abstract void realizarMision();

    public abstract void ejecutarMision();

//#########################################
    public void agregar() {
        //#############PARA DRONE DE RESCATE####################
        Ubicacion ubicacionP = new Ubicacion(1, 8, 3);
        Persona persona = new Persona("persona", ubicacionP);
        //#################################

        //#############PARA DRONE DE REPARTO####################
        Ubicacion ubicacionR = new Ubicacion(7, 5, 6);
        Paquete paquete1 = new Paquete("Paquete", ubicacionR);
        //#################################

        Ubicacion edificioUbi = new Ubicacion(14, 41, 10);
        Ubicacion baseUbi = new Ubicacion(16, 18, 51);
        Ubicacion baseUbi1 = new Ubicacion(16, 18, 50);
        Ubicacion ubiCueva = new Ubicacion(17, 19, 51);
        Ubicacion ubiEnemigo = new Ubicacion(8, 4, 3);
        //#############PARA TODOS LOS DRONES####################

        Bases base = new Bases("base", baseUbi1, true);
        Bases base1 = new Bases("base", baseUbi, true);

        //#################################
        objetosEnElArea.add(base);//choca con Reparto
        objetosEnElArea.add(base1);//choca con Reparto
        objetosEnElArea.add(new Obstaculo("edificio", edificioUbi)); //choca con foto
        objetosEnElArea.add(new Obstaculo("cueva", ubiCueva)); //choca con militar
        objetosEnElArea.add(new Obstaculo("enemigo", ubiEnemigo));// choca con rescate
        objetosEnElArea.add(persona);
        objetosEnElArea.add(paquete1);

        /*
        ESTO SIRVE PARA HACER LA PROFUNDIDAD DE OBJETOS
        List<Objeto> nuevosObjetos = new ArrayList<>();

        for (Objeto objeto : objetosEnElArea) {
            if (objeto.getNombre().equals("edificio")) {
                for (int i = 0; i < 10; i++) {
                    Ubicacion ediUbi = new Ubicacion(14, 41, i);
                    Obstaculo edificio = new Obstaculo("edificio", ediUbi);
                    nuevosObjetos.add(edificio);
                }
            }
        }


        objetosEnElArea.addAll(nuevosObjetos);
        
         */
        for (Objeto objeto : objetosEnElArea) {
            mapa.agregarObjeto(objeto, objeto.getUbicacion());
        }
    }

    //#########################################
    public boolean recargarSuministros(Bases base) {
        if (base.getBuena() == true) {
            vida = 100;
            bateria = 100;
            return true;
        }
        return false;
    }

    public enum Estado {
        APAGADO, ENCENDIDO, EN_MISION, EN_REPOSO, DANIADO
    }

    // Método para encender el drone
    public void encender() {
        if (estado == Estado.APAGADO) {
            estado = Estado.ENCENDIDO;
            System.out.println("Drone encendido.");
        } else {
            System.out.println("El drone no puede encenderse en el estado actual: " + estado);
        }
    }

    // Método para apagar el drone
    public void apagar() {
        if (estado == Estado.ENCENDIDO || estado == Estado.EN_REPOSO) {
            estado = Estado.APAGADO;
            System.out.println("Drone apagado.");
        } else {
            System.out.println("El drone no puede apagarse en el estado actual: " + estado);
        }
    }

    // Método para iniciar una misión
    public void iniciarMision() {
        if (estado == Estado.ENCENDIDO) {
            estado = Estado.EN_MISION;
            System.out.println("Mision iniciada.");
        } else {
            System.out.println("El drone no puede iniciar una mision en el estado actual: " + estado);
        }
    }

    // Método para finalizar una misión
    public void finalizarMision() {
        if (estado == Estado.EN_MISION) {
            estado = Estado.EN_REPOSO;
            System.out.println("Mision finalizada.");
        } else {
            System.out.println("El drone no puede finalizar una mision en el estado actual: " + estado);
        }
    }

    // Método para recibir daño
    public boolean recibirDanio() {
        Random random = new Random();
        boolean randomBoolean = random.nextBoolean();
        //boolean randomBoolean = true;
        if (randomBoolean == true) {
            bateria -= 1;
            estado = Estado.DANIADO;
            System.out.println("Drone daniado.");
            this.vida -= 1;
            return true;
        }
        return false;
    }

    // Método para obtener el estado actual del drone
    public Estado getEstado() {
        return estado;
    }

    public abstract void choco(List<Objeto> objetosEnElArea);

    public abstract void evitarChoque(List<Objeto> objetosEnElArea);

//#########################################
    public double EstadoBateria() {
        if (bateria <= 0) {
            System.out.println("El drone se quedo sin bateria y cayo");
            return 0;
        }
        return bateria;
    }

    public double consumo(int i) {
        double consumo = 0.1 * i;
        return consumo;
    }

    public void subir() {
        this.ubicacionActual.aumentarZ();
        bateria -= consumo(1);
    }

    public void bajar() {
        this.ubicacionActual.disminuirZ();
        bateria -= consumo(1);
    }

    public void avanzar() {
        this.ubicacionActual.aumentarY();
        bateria -= consumo(1);
    }

    public void retroceder() {
        this.ubicacionActual.disminuirY();
        bateria -= consumo(1);
    }

    public void izquierda() {
        this.ubicacionActual.aumentarX();
        bateria -= consumo(1);
    }

    public void derecha() {
        this.ubicacionActual.disminuirX();
        bateria -= consumo(1);
    }

    public void volverBase() {
        if (estado == Estado.ENCENDIDO || estado == Estado.EN_REPOSO || estado == Estado.EN_MISION) {
            Ubicacion base = new Ubicacion(0, 0, 0);
            if (moverA(base.getX(), base.getY(), base.getZ())) {
                System.out.println("el drone regreso a la base");
                finalizarMision();
                mapa.eliminarObjeto(ubicacionActual);
            }
        }
    }

    public abstract void detectar(int x, int y, int z);

    public boolean moverA(int objX, int objY, int objZ) {
        if (estado == Estado.APAGADO) {
            return false;
        }

        Ubicacion objetivo = new Ubicacion(objX, objY, objZ);

        if (ubicacionActual.getZ() == objZ && ubicacionActual.getX() == objX && ubicacionActual.getY() == objY) {
            return true;
        }
        if (bateria < consumo(1)) {
            return false;
        }

        if (EstadoBateria() > consumo(1)) {
            if (ubicacionActual.getZ() < objZ) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                subir();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            } else if (ubicacionActual.getZ() > objZ) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                bajar();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            }
        }

        if (EstadoBateria() > consumo(1)) {
            if (ubicacionActual.getX() < objX) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                izquierda();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            } else if (ubicacionActual.getX() > objX) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                derecha();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            }
        }
        if (EstadoBateria() > consumo(1)) {
            if (ubicacionActual.getY() < objY) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                avanzar();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            } else if (ubicacionActual.getY() > objY) {
                detectar(ubicacionActual.getX(), ubicacionActual.getY(), ubicacionActual.getZ());
                retroceder();
                choco(objetosEnElArea);
                //System.out.println("Moviendo drone a la ubicación: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
            }
        }

        return moverA(objX, objY, objZ);
    }

    public int calcularDistancia(Ubicacion objetivo, Ubicacion ubicacionActual) {
        return (int) Math.sqrt(Math.pow(objetivo.getX() - ubicacionActual.getX(), 2) + Math.pow(objetivo.getY() - ubicacionActual.getY(), 2) + Math.pow(objetivo.getZ() - ubicacionActual.getZ(), 2));
    }

//#########################################
    public abstract boolean objetivo();

    public void informacion() {
        System.out.println("El id es " + id);
        System.out.println("El modelo es " + modelo);
        System.out.println("Ubicacion: " + ubicacionActual.getX() + ", " + ubicacionActual.getY() + ", " + ubicacionActual.getZ());
    }
}
