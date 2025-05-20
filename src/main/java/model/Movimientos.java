package CITIM21_09.model;

import es.upm.etsisi.fis.model.IMovimiento;

public class Movimientos implements IMovimiento {

    private long partidaId;
    private int fila;    //x,y
    private int columna;
    private long time;


    public Movimientos(long partidaId, int fila, int columna, long time){
        this.partidaId=partidaId;
        this.fila=fila;
        this.columna=columna;
        this.time=time;
    }

    @Override
    public IMovimiento cloneMovimiento() {
        return new Movimientos(this.partidaId,this.fila,columna,this.time);
    }

    @Override
    public void setPartidaId(Long partidaId) {
        if (partidaId != null) {
            this.partidaId = partidaId;
        }
    }

    @Override
    public void setFila(int fila) {
        this.fila=fila;
    }

    @Override
    public void setColumna(int columna) {
        this.columna=columna;
    }

    @Override
    public void setTime(long time) {
        this.time=time;
    }

    public long getPartidaId() {
        return partidaId;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public long getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Movimientos{" +
                "partidaId=" + partidaId +
                ", fila=" + fila +
                ", columna=" + columna +
                ", time=" + time +
                '}';
    }
}
