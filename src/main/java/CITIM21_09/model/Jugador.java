package CITIM21_09.model;

import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;
import es.upm.etsisi.fis.model.algoritmo.Algoritmo;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class Jugador implements IJugador {    //puede darse baja

    private String nombre;

    private List<IMovimiento> movimientos;
    private List<IPuntuacion> puntuaciones;


    public Jugador(String nombre){
        this.nombre=nombre;
        movimientos=new ArrayList<>();
        puntuaciones=new ArrayList<>();


    }



    @Override
    public boolean aceptarAccionComplementaria(TBarcoAccionComplementaria tBarcoAccionComplementaria, int i) {
        return (i>0);   //si hay i=cantidad se puede aceptar
    }

    @Override
    public int[] realizaTurno(char[][] tablero) {  //vistas PENDIENTE
        int[] ab= new int[2];
        Scanner scanner=new Scanner(System.in);
        System.out.println("Fila(x)");
        ab[0]= scanner.nextInt();
        System.out.println("Columna(y)");
        ab[1]=scanner.nextInt();
        return ab;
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
