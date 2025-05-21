package CITIM21_09.model;

import CITIM21_09.view.vistaComandos.Command;
import CITIM21_09.view.MenuVista;

import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

public class Menu {

    private List<Command> options;
    private List<Command> originalOptions;
    //private CJugador cJugador;
    private MenuVista vista;
    private boolean exit;

    public Menu() {
        options=new ArrayList<>();
        //cJugador=new CJugador();
        vista=new MenuVista();
        exit=false;
    }

    public void run(){
        int opcion;boolean ok;
        Scanner scanner=new Scanner(System.in);
        vista.printMenu();

        do {
            System.out.print("Seleccione una opción: \n");
            vista.printOpcion(this.options);
            opcion=scanner.nextInt();
            ok= 0<=opcion && opcion<=this.options.size();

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

    public void restoreOptions(){
        if (originalOptions != null) {
            options.clear();
            options.addAll(originalOptions);
            originalOptions = null;
        }
    }

    public void removeOptions(){
        originalOptions = new ArrayList<>(options);
        options.clear();
    }


    public void exitRequest() {
        this.exit=true;
    }

    public void registerRequest(Command command) {
        addOptions(command);
    }



}



