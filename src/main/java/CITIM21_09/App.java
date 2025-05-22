package CITIM21_09;

import CITIM21_09.controller.SesionControlador;
import CITIM21_09.model.Puntuacion;
import es.upm.etsisi.fis.model.IPuntuacion;
import servidor.ExternalLDAP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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


        //Jugador jugador= jugadorHumano;

        //CJugador cJugador=new CJugador();
        //JugadorHumano a=new JugadorHumano("Juan","juan@alumnos.upm.es","1235123");
        //cJugador.crearJugador(a);
        //cJugador.guardarJugadoresEnArchivo();

        //
        //ed745e64aa689ed205323165d424cc7e juan@alumnos.upm.es
        //System.out.println(ExternalLDAP.LoginLDAP());



        /* vertop10
        List<Puntuacion> puntuaciones=new ArrayList<>();
        puntuaciones.add(new Puntuacion(1, 120));
        puntuaciones.add(new Puntuacion(2, 300));
        puntuaciones.add(new Puntuacion(4, 12230));
        puntuaciones.add(new Puntuacion(6, 30230));
        puntuaciones.add(new Puntuacion(7, 1220));
        puntuaciones.add(new Puntuacion(8, 3100));
        puntuaciones.add(new Puntuacion(9, 1220));
        puntuaciones.add(new Puntuacion(10, 3050));

        List< IPuntuacion> lista =puntuaciones.stream()
                .sorted(Comparator.comparingLong(Puntuacion::getPuntos).reversed()) // orden descendente
                .limit(10)
                .collect(Collectors.toList());

        lista.forEach(System.out::println);*/

        SesionControlador.getInstance().start();

    }
}
