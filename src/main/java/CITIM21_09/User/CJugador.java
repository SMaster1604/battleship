package CITIM21_09.User;

import es.upm.etsisi.fis.model.IJugador;
import servidor.Autenticacion;

import java.util.ArrayList;

public class CJugador {

    private ArrayList<Jugador> jugadores;

    public CJugador(){
        this.jugadores=new ArrayList<>();
    }

    public JugadorHumano crearJugador(JugadorHumano jugador){
        Autenticacion autenticacion= new Autenticacion();
        if ( autenticacion.existeCuentaUPM(jugador.getEmail())){
            jugadores.add(jugador);
        }
        return jugador;
    }//nada




}
