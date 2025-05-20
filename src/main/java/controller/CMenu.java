package controller;

import view.vistaComandos.Command;
import view.MenuVista;
import view.vistaComandos.ComandosPublicos.ExitVista;
import view.vistaComandos.ComandosPublicos.LoginVista;

import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

public class CMenu implements controller.MenuEventos {

    private List<Command> options;
    private MenuVista vista;
    private Scanner scanner;
    private boolean exit;

    public CMenu() {
        options=new ArrayList<>();
        scanner=new Scanner(System.in);
        vista=new MenuVista();
        exit=false;
    }

    public void run(){
        int opcion;
        vista.printMenu();
        boolean ok;
        do {
            System.out.print("Seleccione una opción: \n");
            vista.printOpcion(this.options);
            opcion=scanner.nextInt();
            ok= 0<=opcion && opcion< this.options.size();

            if (!ok){
                vista.mostrarMensaje("Numero introducido erroneo");
            }
            this.options.get(opcion-1).execute();

        } while (!exit);

        System.out.println("Saliendo...");
    }

    public void addOptions(ExitVista command) {  //Rellenar comando
        this.options.add((Command) command);
    }


    @Override
    public void exitRequest() {
        this.exit=true;
    }


    public void addOptions(LoginVista loginVista) {

    }
}



