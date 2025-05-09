package CITIM21_09.User;

import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;

import java.util.*;

public abstract class Jugador implements IJugador {

    private int id;
    private String nombre;
    private ArrayList<Puntuacion> puntuacion;
    //private String contra;
    private int intentos;
    private Date tiempoBloqueo;

    public Jugador(int id, String nombre){
        this.id=id;
        this.nombre=nombre;
        puntuacion=new ArrayList<>();
        intentos=3;

    }


    public String getNombre() {
        return this.nombre;
    }


    public int getIntentos() {
        return intentos;
    }


    public Date getTiempoBloqueo() {
        return this.tiempoBloqueo;
    }


    public void setIntentos(int intentos) {
        this.intentos=intentos;
    }


    public void setTiempoBloqueo() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MINUTE, 15); //15 m bloqueo
        tiempoBloqueo = cal.getTime();
    }




    public boolean bloqueado() {
        Date ahora = new Date();
        return !ahora.after(tiempoBloqueo); //si no es despues
    }

    public boolean aceptarAccionComplementaria(TBarcoAccionComplementaria var1, int var2) {
        return false;
    }

    public int[] realizaTurno(char[][] var1) {
        return null;
    }

    public void addMovimiento() {

    }


    public void addPuntuacion(Puntuacion puntos) {
        this.puntuacion.add(puntos);
    }

    public List<IMovimiento> getMovimientos() {
        return null;
    }

    public List<IPuntuacion> getPuntuaciones() {
        return null;
    }


}
