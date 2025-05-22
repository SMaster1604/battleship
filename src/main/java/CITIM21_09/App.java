package CITIM21_09;

import CITIM21_09.controller.CJugador;
import CITIM21_09.model.Jugador;
import CITIM21_09.model.JugadorHumano;
import CITIM21_09.model.Menu;
import CITIM21_09.view.vistaComandos.ComandosPublicos.ExitVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.LoginVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.RegisterVista;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 */
public class App
{

    public static void main( String[] args )
    {

        //prueba de inicio

        //JugadorVista jugadorVista=new JugadorVista();
        //Autenticacion autenticacion=new Autenticacion();

        //SesionControlador sesionControlador=new SesionControlador(jugadorVista);
        //sesionControlador.login();
        //sesionControlador.registrar("Admin","Admin@alumnos.upm.es");

        //prueba de partida
        /*
        Algoritmo algoritmo=new NormalAlgoritmo();
        Scanner scanner=new Scanner(System.in);
        ControladorPartida controladorPartida=ControladorPartida.getInstance(scanner);

        //Maquina maquina=new Maquina("Maquina", TDificultad.FACIL,algoritmo );
        JugadorHumano jugador=new JugadorHumano("Juan","juan@alumnos.upm.es");

        controladorPartida.crearPartida(jugador,jugador.getNewPuntuacion(12),jugador.getNewMovimientos(12));
        */

/*
        Menu menu =new Menu();
        menu.addOptions(new ExitVista(menu));
        menu.addOptions(new LoginVista(menu));
        menu.addOptions(new RegisterVista(menu));
        menu.run();

*/

        CJugador cJugador=new CJugador();
        //JugadorHumano a=new JugadorHumano("Juan","juan@alumnos.upm.es","1235123");
        //cJugador.crearJugador(a);
        //cJugador.guardarJugadoresEnArchivo();
        cJugador.get();

    }
}
