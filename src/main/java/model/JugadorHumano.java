package CITIM21_09.model;

import es.upm.etsisi.fis.model.IMovimiento;
import es.upm.etsisi.fis.model.IPuntuacion;
import servidor.ObtencionDeRol;
import servidor.UPMUsers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class JugadorHumano extends Jugador {
    private final static int INTENTOS_BASE=3;


    private int intentos;

    public JugadorHumano(String nombre, String id) {
        super(nombre,id);
        intentos=INTENTOS_BASE;
    }

    @Override
    public void abstractverPuntos() {
        if (!super.getPuntuaciones().isEmpty()){
            List<IPuntuacion> top10=getTop10Puntuacion();
            for ( IPuntuacion puntuacion : top10){
                System.out.println(puntuacion.toString());
            }
        }else {
            System.out.println("No tienes Puntuaciones. Juega una Partida!!!");
        }
    }

    public int getIntentos(){  //act intentos
        return intentos;
    }

    public void setIntentos(int i){   //usar get-1
        intentos=i;
    }


    private List<IPuntuacion> getTop10Puntuacion(){
        List<IPuntuacion> lista= super.getPuntuaciones().stream()
                .sorted(Comparator.comparingLong(IPuntuacion::getPuntos).reversed()) // orden descendente
                .limit(10)
                .collect(Collectors.toList());
            return lista;
    }





}
