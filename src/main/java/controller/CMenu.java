package CITIM21_09.controller;

import CITIM21_09.view.vistaComandos.Command;
import CITIM21_09.view.MenuVista;

import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

public class CMenu implements MenuEventos {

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

    public void addOptions(Command command) {  //Rellenar comando
        this.options.add(command);
    }


    @Override
    public void exitRequest() {
        this.exit=true;
    }


}



