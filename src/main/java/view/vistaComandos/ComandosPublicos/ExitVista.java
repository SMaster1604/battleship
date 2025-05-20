package view.vistaComandos.ComandosPublicos;

import controller.MenuEventos;
import view.vistaComandos.Command;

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