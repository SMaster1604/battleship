package CITIM21_09.controller;


import CITIM21_09.view.JugadorVista;

import servidor.Autenticacion;


import java.util.ArrayList;
import java.util.Scanner;

public class SesionControlador {

    //private static final String FICHERO_JUGADORES = "jugadores.dat"; //posicion

    private JugadorVista vista;
    private Autenticacion autenticacion;


    public SesionControlador(JugadorVista vista, Autenticacion autenticacion){
        this.vista=vista;
        this.autenticacion=autenticacion;
    }


    public void login(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Seleccione un número:");
        System.out.println("1 - LDAP");
        System.out.println("2 - Redes Sociales");
        int opcion=scanner.nextInt();

        while ( opcion != 1 && opcion != 2 ){
            System.out.println("Introduce un número");
        }

        if(opcion==1){ vista.mostrarLoginLDAP(); }else{
            vista.mostrarLoginRRSS();
        }

    }

    /*
    private void guardarJugador(Jugador jugador) {
        //List<Jugador> lista = cargarJugadores();
        //lista.add(jugador);
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FICHERO_JUGADORES))) {
            out.writeObject(jugador);
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar jugador: " + e.getMessage());
        }
    }

    private List<Jugador> cargarJugadores() {
        File file = new File(FICHERO_JUGADORES);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Jugador>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarMensaje("Error al cargar jugadores, iniciando lista vacía.");
            return new ArrayList<>();
        }
    }*/


}
