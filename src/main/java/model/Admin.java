package CITIM21_09.model;

import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;

import java.util.List;
import java.util.Map;

public class Admin extends Jugador {    //no puede darse baja

    private String nombre;
    private Map<Jugador,Puntuacion> puntuacionMap;

    public Admin(String nombre,String email,String contra){
        super(nombre,contra,email);
    }

    public void getAllPuntuaciones() {
        for (Map.Entry<Jugador, Puntuacion> entry : puntuacionMap.entrySet()) {
            System.out.println("Jugador: " + entry.getKey().getNombre() + " - Puntuación: " + entry.getValue());
        }
    }


}
