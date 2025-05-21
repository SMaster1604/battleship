package CITIM21_09.controller;

import CITIM21_09.model.Jugador;
import CITIM21_09.model.JugadorHumano;
import es.upm.etsisi.fis.model.IJugador;
import utilidades.Cifrado;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class CJugador {

    private final static String RUTA_LISTA_NEGRA="src/main/resources/list_raw.txt";
    private static final String RUTA_DATOS = "src/main/resources/datos.txt"; //posicion

    private ArrayList<Jugador> jugadores;
    private static List<String> listaNegra;

    public CJugador(){
        jugadores=new ArrayList<>();
        cargarJugadoresDesdeArchivo();
        listaNegra=cargarListaNegra();
    }

    public IJugador getJugador(String nombre) {
        for( IJugador jugador : jugadores){
            if(jugador.getNombre().equals(nombre)){
                return jugador;
            }
        }
        return null;
    }

    public void crearJugador(Jugador jugador){  //lista negra
        if ((getJugador(jugador.getNombre())==null) && !listaNegra.contains(jugador.getNombre())){
            jugadores.add(jugador);
        }else {
            System.out.println("No se puede usar ese nombre para el jugador");
        }
    }

    public void darBaja(JugadorHumano jugador){  //solo jugador puede dar baja
        if(getJugador(jugador.getNombre())!=null){
            jugadores.remove(jugador);
        }
    }

    private static List<String> cargarListaNegra() {
        List<String> lista = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(RUTA_LISTA_NEGRA))) {
                String linea;
                while ((linea = reader.readLine()) != null) {
                    linea = linea.trim();
                    if (!linea.isEmpty() && !linea.startsWith("#")) {
                        lista.add(linea.toLowerCase());
                    }
                }
            } catch (IOException e) {
            System.err.println("Error al cargar la lista negra: " + e.getMessage());
        }
        return lista;
    }


    public void guardarJugadoresEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_DATOS))) {
            for (Jugador jugador : jugadores) {
                writer.write(jugador.getNombre() + " " + Cifrado.cifrar(jugador.getContra()) + " " + jugador.getEmail());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("No se pudo guarda: "+e.getMessage());
        }
    }


    public void cargarJugadoresDesdeArchivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader(RUTA_DATOS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.trim().split(" ");
                if (partes.length == 3) {
                    String nombre = partes[0];
                    String contrasena = partes[1];
                    String email = partes[2];
                    jugadores.add(new JugadorHumano(nombre, email, contrasena));
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo cargar: "+e.getMessage());
        }
    }




}
