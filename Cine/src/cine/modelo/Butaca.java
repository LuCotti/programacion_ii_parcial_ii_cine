package cine.modelo;

import java.io.Serializable;

public class Butaca implements Serializable {
    private final int fila;
    private final int columna;
    private boolean libre = true;

    public Butaca(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean estaLibre() {
        return libre;
    }

    public boolean reservar() {
        if (this.libre) {
            this.libre = false;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        int nroFila = fila + 1;
        int nroColumna = columna + 1;
        return "" + nroFila + nroColumna;
    }
}
