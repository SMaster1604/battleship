package CITIM21_09.model;

import es.upm.etsisi.fis.model.IMovimiento;

public class Movimientos implements IMovimiento {

    private long partidaId;
    private int fila;    //x,y
    private int columna;
    private long time;


    public Movimientos(long id, int x, int y, long time){
        this.partidaId=id;
        this.fila=x;
        this.columna=y;
        this.time=time;
    }

    @Override
    public IMovimiento cloneMovimiento() {
        return new Movimientos(partidaId,fila,columna,time);
    }

    @Override
    public void setPartidaId(Long aLong) {
        this.partidaId=aLong;
    }

    @Override
    public void setFila(int i) {
        this.fila=i;
    }

    @Override
    public void setColumna(int i) {
        this.columna=i;
    }

    @Override
    public void setTime(long l) {
        this.time=l;
    }



}
