package CITIM21_09.model;

import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;

import java.util.List;
import java.util.Map;

public class Admin implements IJugador {    //no puede darse baja

    private String nombre;
    private Map<Jugador,Puntuacion> puntuacionMap;
    private List<IMovimiento> movimientos;
    private List<IPuntuacion> puntuaciones;

    public Admin(){

    }

    public Map<Jugador,Puntuacion> getPuntuacionMap(){
        return this.puntuacionMap;
    }


    @Override
    public boolean aceptarAccionComplementaria(TBarcoAccionComplementaria tBarcoAccionComplementaria, int i) {
        return (i>0);   //si hay i=cantidad se puede aceptar
    }

    @Override
    public int[] realizaTurno(char[][] chars) {  //vistas PENDIENTE

        return new int[0];
    }

    @Override
    public void addMovimiento(IMovimiento iMovimiento) {
        this.movimientos.add(iMovimiento.cloneMovimiento());
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public void addPuntuacion(IPuntuacion iPuntuacion) {
        this.puntuaciones.add(iPuntuacion.clonePuntuacion());
    }

    @Override
    public List<IMovimiento> getMovimientos() {
        return this.movimientos;
    }

    @Override
    public List<IPuntuacion> getPuntuaciones() {
        return this.puntuaciones;
    }


}
