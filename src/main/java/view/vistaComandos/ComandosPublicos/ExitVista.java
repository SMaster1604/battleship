package CITIM21_09.view.vistaComandos.ComandosPublicos;

import CITIM21_09.view.vistaComandos.Command;

public class ExitVista implements Command {

    private String name;

    public ExitVista() {
        name = "Exit";
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {
        System.out.println("exit");

    }
}