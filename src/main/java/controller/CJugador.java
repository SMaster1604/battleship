package CITIM21_09.controller;

import CITIM21_09.model.Jugador;

import java.util.ArrayList;

public class CJugador {

    private ArrayList<Jugador> jugadores;

    public CJugador(){
        jugadores=new ArrayList<>();
    }

    public Jugador getJugador(String nombre) {
        for( Jugador jugador : jugadores){
            if(jugador.getNombre().equals(nombre)){
                return jugador;
            }
        }
        return null;
    }

    public void crearJugador(Jugador jugador){
        jugadores.add(jugador);
    }

    public void darBaja(Jugador jugador){
        jugadores.remove(jugador);
    }



}
