package CITIM21_09.User;

import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import servidor.Correo;
import servidor.Autenticacion;
import servidor.ObtencionDeRol;
import servidor.UPMUsers;

import java.util.ArrayList;
import java.util.HashMap;

public class JugadorHumano extends Jugador{
    private String email;
    //private ArrayList<Puntuacion> puntuacion;
    HashMap<Integer,Puntuacion> puntuacion;
    private UPMUsers upmUsers;

    public JugadorHumano(String nombre, String email, String contra) {
        super(nombre,contra);
        puntuacion=new HashMap<>();
        //registrar(email,contra);
        upmUsers= ObtencionDeRol.get_UPM_AccountRol(email);
    }


    //public void registrar(String email, String contrasenia){
    //    this.email = email;
    //    this.contrasenia = contrasenia;
    //}
    public void iniciarPartida(){

    }
    public void verTop10Puntuaciones(){

    }
    public void configurarAccesibilidad(){

    }
    public void visualizarPuntuaciones(){

    }
    public void darDeBaja(){

    }

    public String getEmail(){
        return this.email;
    }

    @Override
    public void addMovimiento(IMovimiento iMovimiento) {

    }

    @Override
    public void addPuntuacion(IPuntuacion iPuntuacion) {

    }
}
