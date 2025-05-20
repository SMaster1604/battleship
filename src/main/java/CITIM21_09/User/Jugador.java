package CITIM21_09.User;

import CITIM21_09.model.Movimientos;
import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import es.upm.etsisi.fis.model.TBarcoAccionComplementaria;

import java.util.*;

public abstract class Jugador implements IJugador {

    private String nombre;
    private String email;
    // private String contra;
    //private int intentos;
    //private Date tiempoBloqueo;
    private List<IMovimiento> movimientos;
    //protected?
    private List<IPuntuacion> puntuaciones;


    public Jugador(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        this.movimientos = new ArrayList<>();
        this.puntuacions = new ArrayList<>();
        //intentos=3;
    }


    public String getNombre() {
        return this.nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMovimientos(List<IMovimiento> movimientos) {
        this.movimientos = movimientos;
    }

    public void setPuntuaciones(List<IPuntuacion> puntuaciones) {
        this.puntuaciones = puntuaciones;
    }

    /*

        public void setTiempoBloqueo() {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.MINUTE, 15); //15 m bloqueo
            tiempoBloqueo = cal.getTime();
        }
        public boolean bloqueado() {
            Date ahora = new Date();
            return !ahora.after(tiempoBloqueo); //si no es despues
        }
    */
    @Override
    public boolean aceptarAccionComplementaria(TBarcoAccionComplementaria tipo, int cantidadDisponible) {
        return (cantidadDisponible > 0);
        //NO SE QUE PONER AQUI 100% HAY ALGO AQUI, LEER ENUNCIADO VOSOTROS - Rui
    }

    @Override
    public int[] realizaTurno(char[][] var1) {
        return null; //100% CAMBIAR ALGO AQUI
    }

    public void addMovimiento(IMovimiento iMovimiento) {
        if (iMovimiento != null)
            this.movimientos.add(iMovimiento.cloneMovimiento());
    }

    @Override
    public void addPuntuacion(IPuntuacion iPuntuacion) {
        if (iPuntuacion != null)
            this.puntuaciones.add(iPuntuacion.clonePuntuacion());
    }


    @Override
    public List<IMovimiento> getMovimientos() {
        return new ArrayList<>(this.movimientos);
    }

    @Override
    public List<IPuntuacion> getPuntuaciones() {
        return new ArrayList<>(this.puntuaciones);
    }

    public IPuntuacion crearNuevaPuntuacionParaPartida(long partidaId) {
        Puntuacion p = new Puntuacion(partidaId, 0);
        return p;
    }

    public IMovimiento crearNuevoMovimientoParaPartida(long partidaId, int fila, int col, long time) {
        return new Movimientos(partidaId, fila, col, time);
    }

    //NI IDEA A PARTIR DE AQUI ME LO PUSO EL GPT esto XDDDDDD
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return nombre.equals(jugador.nombre) && email.equals((jugador.email));
    }
    @Override
    public int hasCode(){
        return java.util.Objects.hash(nombre,email);
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", movimientos=" + movimientos +
                ", puntuaciones=" + puntuaciones +
                '}';
    }
}
