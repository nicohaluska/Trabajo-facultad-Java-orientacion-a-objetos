package com.mycompany.sistemadrones;

import java.util.LinkedList;
import java.util.List;

public class SistemaDrones {

    private static Mapa mapa = new Mapa(); // Ahora mapa es estático

    public static void main(String[] args) {

        List<Objeto> objetosEnElArea = new LinkedList<>();

        Ubicacion ubicacion1 = new Ubicacion(1, 2, 3);
        Ubicacion ubicacion2 = new Ubicacion(4, 5, 6);
        Ubicacion ubicacion3 = new Ubicacion(7, 8, 9);
        Ubicacion ubicacion4 = new Ubicacion(9, 4, 3);
        Ubicacion ubicacion5 = new Ubicacion(9, 3, 3);

        Drone droneReparto = new DroneReparto(1, "ModeloRepa", 10.5, ubicacion1, objetosEnElArea);
        Drone droneFotografia = new DroneFotografia(2, "ModeloFoto", 4.0, ubicacion2, objetosEnElArea);
        Drone droneRescate = new DroneRescate(3, "ModeloR", 5, ubicacion3, objetosEnElArea);
        Drone droneMilitar = new DroneMilitar(4, "ModeloMilitar", 0, ubicacion4, objetosEnElArea);
        Drone droneMilitar1 = new DroneMilitar(4, "ModeloMilitar1", 0, ubicacion5, objetosEnElArea);

        objetosEnElArea.add(droneReparto);
        objetosEnElArea.add(droneFotografia);
        objetosEnElArea.add(droneRescate);
        objetosEnElArea.add(droneMilitar);
        objetosEnElArea.add(droneMilitar1);


        Drone[] drones = {droneReparto, droneFotografia, droneRescate, droneMilitar};
/*
        mapa.agregarObjeto(droneReparto, ubicacion1);
        mapa.agregarObjeto(droneFotografia, ubicacion2);
        mapa.agregarObjeto(droneRescate, ubicacion3);
        mapa.agregarObjeto(droneMilitar, ubicacion4);
        mapa.agregarObjeto(droneMilitar1, ubicacion5);
*/
        droneFotografia.agregar();
        //mapa.mostrarMapa();

        for (Drone drone : drones) {
            mapa.mostrarMapa();
            System.out.println();
            drone.informacion();
            drone.realizarMision();
            System.out.println("La bateria es de " + drone.EstadoBateria());
            drone.ejecutarMision();
            System.out.println("la betria despues de la mision es de " + drone.EstadoBateria());
            System.out.println();
            System.out.println();
        }
        mapa.mostrarMapa();
    }
}
