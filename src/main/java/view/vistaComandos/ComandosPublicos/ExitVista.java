package CITIM21_09.view.vistaComandos.ComandosPublicos;

import CITIM21_09.controller.MenuEventos;
import CITIM21_09.view.vistaComandos.Command;

public class ExitVista implements Command {

    private String name;
    private MenuEventos eventos;

    public ExitVista(MenuEventos eventos) {
        name = "Exit";
        this.eventos=eventos;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {
        System.out.println("exit");
        eventos.exitRequest();
    }

}