package CITIM21_09;

import CITIM21_09.controller.CMenu;
import CITIM21_09.controller.SesionControlador;
import CITIM21_09.model.Jugador;
import CITIM21_09.model.JugadorHumano;
import CITIM21_09.view.JugadorVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.ExitVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.LoginVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.RegisterVista;
import es.upm.etsisi.fis.controller.ControladorPartida;
import es.upm.etsisi.fis.model.IJugador;
import es.upm.etsisi.fis.model.Maquina;
import es.upm.etsisi.fis.model.TDificultad;
import es.upm.etsisi.fis.model.algoritmo.Algoritmo;
import es.upm.etsisi.fis.model.algoritmo.NormalAlgoritmo;
import servidor.Autenticacion;

import java.util.ArrayList;
import java.util.Scanner;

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


        CMenu cMenu=new CMenu();
        cMenu.addOptions(new ExitVista(cMenu));
        cMenu.addOptions(new LoginVista());
        cMenu.addOptions(new RegisterVista());
        cMenu.run();


    }
}
