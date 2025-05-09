package CITIM21_09.User;

import es.upm.etsisi.fis.model.IPuntuacion;

public class Puntuacion implements IPuntuacion {

    private long idPartida;
    private long puntos;


    public Puntuacion(long idPartida){
        puntos=0;
        this.idPartida=idPartida;
    }

    @Override
    public long getPuntos() {
        return this.puntos;
    }

    @Override
    public IPuntuacion clonePuntuacion() {
        return null;
    }

    @Override
    public void setPuntuacion(long l) {
        this.puntos=l;
    }

    @Override
    public void setPartidaId(Long aLong) {
        idPartida= aLong;
    }

}
