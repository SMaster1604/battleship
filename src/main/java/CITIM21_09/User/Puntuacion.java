package CITIM21_09.User;

import es.upm.etsisi.fis.model.IPuntuacion;

public class Puntuacion implements IPuntuacion {

    private long partidaId;
    private long puntos;


    public Puntuacion(long partidaId, long puntos){
        this.partidaId =partidaId;
        this.puntos = puntos;
    }

    @Override
    public long getPuntos() {
        return puntos;
    }

    @Override
    public IPuntuacion clonePuntuacion() {
        return new Puntuacion(this.partidaId, this.puntos);
    }
    @Override
    public void setPartidaId(long partidaId) {
        if(partidaId != null)
            this.partidaId = partidaId;
    }

    public long getPartidaId() {
        return partidaId;
    }

    @Override
    public String toString() {
        return "Puntuacion{" +
                "partidaId=" + partidaId +
                ", puntos=" + puntos +
                '}';
    }
}
