package cine.modelo;

import java.io.Serializable;

public class Sala implements Serializable {
    private final int numeroSala;
    private final String pelicula;
    Butaca[][] butacas = new Butaca[4][6];

    public Sala(int numeroSala, String pelicula) {
        this.numeroSala = numeroSala;
        this.pelicula = pelicula;
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                butacas[i][j] = new Butaca(i, j);
            }
        }
    }

    public int getNumeroSala() {
        return numeroSala;
    }
    
    public String getPelicula() {
        return pelicula;
    }
    
    public Butaca[][] getButacas() {
        return butacas;
    }
}
