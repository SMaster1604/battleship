package CITIM21_09.controller;

import CITIM21_09.view.vistaComandos.Command;
import CITIM21_09.view.MenuVista;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import java.util.Scanner;

public class CMenu {

    private List<Command> options;
    private MenuVista vista;
    private Scanner scanner;


    public CMenu() {
        options=new ArrayList<>();
        scanner=new Scanner(System.in);
        vista=new MenuVista();
    }

    public void run(){
        int Opcion;
        vista.printMenu();
        do {
            System.out.print("Seleccione una opción: \n");
            vista.printOpcion(this.options);
            Opcion=scanner.nextInt();

            if (Opcion<=0){return;}

            if (options.get(Opcion-1)!=null) {
                options.get(Opcion-1).execute();   //Opcion-1 [0][1][2]
            } else if (Opcion > this.options.size() ) {
                System.out.println("Opción no válida.");
            }

        } while (Opcion != -1);

        System.out.println("Saliendo...");
    }

    public void addOptions(Command command) {  //Rellenar comando
        this.options.add(command);
    }



}



