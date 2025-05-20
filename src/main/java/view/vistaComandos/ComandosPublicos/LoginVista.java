package CITIM21_09.view.vistaComandos.ComandosPublicos;

import CITIM21_09.view.vistaComandos.Command;

public class LoginVista implements Command {

    private String name;

    public LoginVista(){
        name="Login";
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void execute() {
        System.out.println("login");


    }
}
