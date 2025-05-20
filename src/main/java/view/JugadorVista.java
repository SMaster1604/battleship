package CITIM21_09.view;

import servidor.ExternalLDAP;
import servidor.ExternalRRSS;


import javax.swing.*;


public class JugadorVista {


    public String mostrarLoginLDAP() {
        return ExternalLDAP.LoginLDAP();
    }

    public String mostrarLoginRRSS(){
        return ExternalRRSS.LoginRRSS();
    }


    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }




}
