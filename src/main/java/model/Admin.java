package model;

import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;
import es.upm.etsisi.fis.model.IJugador;
import java.util.List;
import java.util.Map;

public class Admin extends CITIM21_09.model.Jugador {    //no puede darse baja

    private String nombre;
    private Map<CITIM21_09.model.Jugador,Puntuacion> puntuacionMap;

    public Admin(String nombre,String email){
        super(nombre,email);
    }

    public void getAllPuntuaciones() {
        for (Map.Entry<CITIM21_09.model.Jugador, Puntuacion> entry : puntuacionMap.entrySet()) {
            System.out.println("Jugador: " + entry.getKey().getNombre() + " - Puntuación: " + entry.getValue());
        }
    }


}
