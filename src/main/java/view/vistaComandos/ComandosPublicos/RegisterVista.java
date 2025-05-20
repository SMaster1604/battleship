package CITIM21_09.view.vistaComandos.ComandosPublicos;

import CITIM21_09.view.vistaComandos.Command;

public class RegisterVista implements Command {

    private String name;

    public RegisterVista(){
        name="Registrar";
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {
        System.out.println("regitro");

    }

}
