package com.mycompany.sistemadrones;

import com.sun.source.tree.BreakTree;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DroneMilitar extends Drone {

    private int blindaje;
    private List<String> armamento;
    private List<String> misiones;
    private boolean sigilo;
    private boolean iluminacion;
    private int numero_mision;
    private boolean radar;
    private List<String> objetosDetectados;
    private List<Ubicacion> ubiObj;
    private List<Objeto> objetosEnElArea;
    private static Mapa mapa = new Mapa();
    private int vida;

    public DroneMilitar(int id, String modelo, int numero_mision, Ubicacion ubicacion, List<Objeto> objetosEnElArea) {
        super(id, modelo, ubicacion, objetosEnElArea);
        this.misiones = new LinkedList<>();
        this.armamento = new LinkedList<>();
        this.sigilo = false;
        this.iluminacion = true;
        this.numero_mision = numero_mision;
        this.radar = false;
        this.objetosDetectados = new LinkedList<>();
        this.ubiObj = new LinkedList<>();
        this.blindaje = 100;
        this.objetosEnElArea = objetosEnElArea;
        this.vida = 100;
    }

    public boolean activarDesactivarRadar() {
        radar = !radar;
        return radar;
    }

    public boolean activarDesactivarSigilo() {
        sigilo = !sigilo;
        if (sigilo) {
            bateria -= 14;
        }
        return sigilo;
    }

    public boolean activarDesactivarIluminacion() {
        iluminacion = !iluminacion;
        return iluminacion;
    }

    public String elegirMision() {
        misiones.add("destruir base");
        misiones.add("matar enemigo");

        if (numero_mision >= 0 && numero_mision < misiones.size()) {
            return misiones.get(numero_mision);
        } else {
            return "No se encontró la misión";
        }
    }

    public String elegirArma() {
        armamento.add("e.g.");
        armamento.add("misiles");
        armamento.add("balas");

        String mision = elegirMision();
        if (mision.equals("matar enemigo")) {
            return armamento.get(0) + ", " + armamento.get(2);
        } else if (mision.equals("destruir base")) {
            return armamento.get(1);
        } else {
            return "No hay armas para esa misión";
        }
    }

    @Override
    public void realizarMision() {
        System.out.println("Misión: " + elegirMision() + " y se van a utilizar las armas " + elegirArma());
    }

    @Override
    public void detectar(int x, int y, int z) {
        Ubicacion ubicacionActual = new Ubicacion(x, y, z);

        for (Objeto objeto : objetosEnElArea) {
            Ubicacion ubicacion = objeto.getUbicacion();
            int distancia = calcularDistancia(ubicacion, ubicacionActual);
            if (distancia <= 5 && !objeto.getNombre().equals("ModeloMilitar")) { //!objetosDetectados.contains(objeto.getNombre()) &&
                objetosDetectados.add(objeto.getNombre());
                ubiObj.add(ubicacion);

            }
        }
    }

    public void destruir(List<Ubicacion> ubiObj) {
        Misil misil = new Misil("Fat_Man", ubicacionActual, 2, vida + blindaje);

        for (Objeto objeto : objetosEnElArea) {
            Ubicacion objetivo = objeto.getUbicacion();

            // Verifica si la ubicación del objeto fue detectada por el dron
            boolean ubicacionDetectada = false;
            for (Ubicacion ubi : ubiObj) {
                if (ubi.equals(objetivo)) {
                    ubicacionDetectada = true;
                    break;
                }
            }

            if (ubicacionDetectada && (objeto.getNombre().equals("enemigo") || objeto.getNombre().equals("base") || objeto.getNombre().equals("ModeloMilitar1"))) {
                if (moverObjDelDroneMilitar(misil, objetivo.getX(), objetivo.getY(), objetivo.getZ())) {
                    if (objeto.getNombre().equals("base")) {
                        Bases base = (Bases) objeto;
                        if (recargarSuministros(base) == true) {
                            blindaje = 100;
                            System.out.println("Encontraste una base aliada. " + blindaje + " " + vida + " " + EstadoBateria());
                        } else {
                            destruirObjeto(objeto, misil);
                            if (misil.getCantMisiles() == 0) {
                                System.out.println("No hay misiles");
                                return;
                            }
                        }
                    } else {
                        destruirObjeto(objeto, misil);
                        if (misil.getCantMisiles() == 0) {
                            System.out.println("No hay misiles");
                            return;
                        }
                    }
                }
            }
        }
    }

    private void destruirObjeto(Objeto objeto, Misil misil) {
        System.out.println("Cantidad de misiles " + misil.getCantMisiles());
        System.out.println("Objeto " + objeto.getNombre() + " destruido en la ubicación " + objeto.getUbicacion() + " se ha usado el arma " + misil.getNombre());

        misil.decrementarMisil();

        int poder = misil.getPoder();
        int vidaYBlin = vida + blindaje;

        if (poder >= vidaYBlin) {
            System.out.println("El objeto no pudo ante " + misil.getNombre());
            mapa.eliminarObjeto(objeto.getUbicacion());
        }
    }

    public boolean moverObjDelDroneMilitar(Objeto arma, int objX, int objY, int objZ) {
        Ubicacion objetivo = new Ubicacion(objX, objY, objZ);

        if (arma.getUbicacion().equals(objetivo)) {
            return true;
        }
        if (bateria < consumo(1)) {
            return false;
        }

        while (!arma.getUbicacion().equals(objetivo) && EstadoBateria() > consumo(1)) {
            if (arma.getUbicacion().getZ() < objZ) {
                subir();
            } else if (arma.getUbicacion().getZ() > objZ) {
                bajar();
            }

            if (arma.getUbicacion().getX() < objX) {
                izquierda();
            } else if (arma.getUbicacion().getX() > objX) {
                derecha();
            }

            if (arma.getUbicacion().getY() < objY) {
                avanzar();
            } else if (arma.getUbicacion().getY() > objY) {
                retroceder();
            }
        }

        return arma.getUbicacion().equals(objetivo);
    }



public void imprimirObj(List<String> objetivos, List<Ubicacion> ubi) {
    if (objetivos.isEmpty()) {
        System.out.println("No se detectaron objetos en la ubicación proporcionada.");
    } else {
        System.out.println("Objetos detectados: ");
        HashSet<Ubicacion> ubicacionesImpresas = new HashSet<>();
        for (int i = 0; i < objetivos.size(); i++) {
            String nombre = objetivos.get(i);
            Ubicacion ubicacion = ubi.get(i);
            if (!ubicacionesImpresas.contains(ubicacion)) {
                System.out.println(nombre + " " + ubicacion.getX() + " " + ubicacion.getY() + " " + ubicacion.getZ());
                ubicacionesImpresas.add(ubicacion);
            }
        }
    }
}


    @Override
    public void ejecutarMision() {
        encender();
        if (estado == Estado.ENCENDIDO) {
            objetivo();
            iniciarMision();
            if (estado == Estado.EN_MISION) {
                System.out.println("Se han activado/desactivado ");
                System.out.println("El modo sigilo: " + activarDesactivarSigilo());
                System.out.println("Las luces: " + activarDesactivarIluminacion());
                System.out.println("El radar: " + activarDesactivarRadar());

                if (radar) {
                    System.out.println("####################################################");
                    imprimirObj(objetosDetectados, ubiObj);
                    System.out.println("####################################################");
                    destruir(ubiObj);
                    if (recibirDanio()) {
                        blindaje -= 10;
                        if (blindaje > 0) {
                            estado = Estado.EN_MISION;
                        }
                    } else {
                        System.out.println("No recibiste daño");
                    }
                }
                System.out.println("Drone militar llegó al objetivo. Disparando...");
                if (recibirDanio()) {
                    blindaje -= 10;
                    if (blindaje > 0) {
                        estado = Estado.EN_MISION;
                    }
                } else {
                    System.out.println("No recibiste daño");
                }
                System.out.println(getEstado());
                System.out.println("El drone terminó la misión apagando y encendiendo todo");
                activarDesactivarRadar();
                activarDesactivarSigilo();
                activarDesactivarIluminacion();
                System.out.println(getEstado());
                volverBase();
            }
        }
    }

    @Override
    public void informacion() {
        System.out.println("Drone Militar");
        super.informacion();
    }

    @Override
    public boolean objetivo() {
        Ubicacion objetivo = new Ubicacion(17, 19, 51);
        System.out.println("El objetivo está en " + objetivo.getX() + ", " + objetivo.getY() + ", " + objetivo.getZ());
        System.out.println("La distancia entre la base y nuestro objetivo es de " + calcularDistancia(objetivo, ubicacionActual));
        return moverA(objetivo.getX(), objetivo.getY(), objetivo.getZ());
    }

    @Override
    public void choco(List<Objeto> objetosEnElArea) {
        for (Objeto objeto : objetosEnElArea) {
            if (objeto.getNombre().equals("Enemigo")) {
                vida -= 10;
                if (vida <= 0) {
                    estado = Estado.DANIADO;
                }
            } else {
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
