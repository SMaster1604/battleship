package CITIM21_09.model;

import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import servidor.ObtencionDeRol;
import servidor.UPMUsers;

import java.util.ArrayList;


public class JugadorHumano extends Jugador {
    private final static int INTENTOS_BASE=3;

    private UPMUsers rol;
    private int intentos;

    public JugadorHumano(String nombre, String email) {
        super(nombre,email);
        this.rol= ObtencionDeRol.get_UPM_AccountRol(email);
        intentos=INTENTOS_BASE;
    }

    public int getIntentos(){  //act intentos
        return intentos;
    }

    public void setIntentos(int i){   //usar get-1
        intentos=i;
    }

    public void setIntentos(){
        intentos=INTENTOS_BASE;
    }

    public ArrayList<IPuntuacion> getTop10Puntuacion(){
        ArrayList<IPuntuacion> puntos=new ArrayList<>(super.getPuntuaciones());
        ArrayList<IPuntuacion> top10 = new ArrayList<>();

        puntos.sort((p1, p2) -> Long.compare(p2.getPuntos(), p1.getPuntos())); //ordenar de mayor menor

        for (int i = 0; i < 10; i++) {
            if(puntos.get(i)!=null){
                top10.add((Puntuacion) puntos.get(i));
            }
        }
        return top10;
    }


    public IPuntuacion getNewPuntuacion(long id){  //prueba
        Puntuacion a = new Puntuacion(id,0);
        super.getPuntuaciones().add(a);
        return a;
    }

    public IMovimiento getNewMovimientos(long id){   //prueba
        Movimientos b= new Movimientos(id,1,2,2);
        return b;
    }



}
