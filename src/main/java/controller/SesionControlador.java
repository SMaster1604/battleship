package CITIM21_09.controller;



import CITIM21_09.model.Menu;
import servidor.Autenticacion;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;

public class SesionControlador {

    private Menu menu;
    private CJugador cJugador;
    private Autenticacion autenticacion;

    public SesionControlador(){
        cJugador=new CJugador();
        autenticacion=new Autenticacion();
        menu =new Menu();
    }


    public void start(){
        //cMenu.run();
    }




}
