package CITIM21_09.view.vistaComandos.ComandosLogin;

import CITIM21_09.controller.SesionControlador;
import CITIM21_09.model.Jugador;
import CITIM21_09.view.vistaComandos.Command;
import es.upm.etsisi.fis.controller.ControladorPartida;
import es.upm.etsisi.fis.model.IJugador;

import java.util.Random;
import java.util.Scanner;

public class Jugar implements Command {

    private String name;

    public Jugar(){
        this.name="Jugar Partida";
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {
        SesionControlador.getInstance().jugar();
    }
}
