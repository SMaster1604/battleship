package CITIM21_09.User;

import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import servidor.Correo;
import servidor.Autenticacion;

import java.util.ArrayList;

public class JugadorHumano extends Jugador{
    private String email;
    private int partidas;
    private String contrasenia;
    private ArrayList<Puntuacion> puntuacion;

    public JugadorHumano(int id, String nombre, String email, String contra) {
        super(id, nombre);
        registrar(email,contra);
    }


    public void registrar(String email, String contrasenia){
        this.email = email;
        this.contrasenia = contrasenia;
    }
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
