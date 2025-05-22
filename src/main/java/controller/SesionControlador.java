package CITIM21_09.controller;



import CITIM21_09.model.Jugador;
import CITIM21_09.model.JugadorHumano;
import CITIM21_09.model.Menu;
import CITIM21_09.view.vistaComandos.ComandosLogin.Jugar;
import CITIM21_09.view.vistaComandos.ComandosLogin.Logout;
import CITIM21_09.view.vistaComandos.ComandosLogin.VerPuntuacion;
import CITIM21_09.view.vistaComandos.ComandosPublicos.ExitVista;
import CITIM21_09.view.vistaComandos.ComandosPublicos.LDAP;
import CITIM21_09.view.vistaComandos.ComandosPublicos.RSS;
import CITIM21_09.view.vistaComandos.Command;
import es.upm.etsisi.fis.controller.ControladorPartida;


import java.util.Random;
import java.util.Scanner;

public class SesionControlador {

    private Menu menu;
    private CJugador cJugador;
    private Jugador jugadoract;
    private Scanner scanner;
    private static SesionControlador instance;

    private SesionControlador(){
        cJugador=new CJugador();
        scanner=new Scanner(System.in);
        jugadoract=null;
        this.menu = new Menu();
    }

    public void start(){
        menu.addOptions(new LDAP());
        menu.addOptions(new RSS());
        menu.addOptions(new ExitVista());
        menu.run();
    }

    public static SesionControlador getInstance() {  // Singleton
        if (instance == null) {
            return instance = new SesionControlador();
        } else {
            return instance;
        }
    }

    public Jugador getJugadoract(){return this.jugadoract;}

    public void login(String credencial){
        if(credencial!=null){
            Jugador jugador=cJugador.getJugador(credencial);
            if( jugador==null){
                System.out.print("Nombre de usuario: ");
                String nombre = scanner.nextLine();
                while (!cJugador.nombreUsable(nombre)){
                    System.out.println("No se puede usar este nombre introduce de nuevo: ");
                    nombre = scanner.nextLine();
                }
                this.jugadoract=new JugadorHumano(nombre,credencial);
                cJugador.crearJugador(jugadoract);
            }else {
                this.jugadoract = jugador;
            }
            logged();
        }
    }

    private void logged(){   //OPCIONES Logueados AQUI
        System.out.println("Bienvenido "+this.jugadoract.getNombre());
        menu.removeOptions();
        menu.addOptions(new Jugar());
        menu.addOptions(new VerPuntuacion());
        menu.addOptions(new Logout());
        menu.addOptions(new ExitVista());
    }
    public void logout(){this.jugadoract=null; menu.restoreOptions();}

    public void exit(){menu.exitRequest();}

    public void jugar(){
        Random random=new Random(); ControladorPartida.getInstance().crearPartida(jugadoract,jugadoract.getNewPuntuacion(random.nextLong()),jugadoract.getNewMovimientos(random.nextLong()));
    }



}
