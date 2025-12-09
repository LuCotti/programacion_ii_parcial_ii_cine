package cine.modelo;

import java.io.Serializable;

public class Entrada implements Serializable {
    private final String cliente;
    private final Sala sala;
    private final Butaca butaca;

    public Entrada(String cliente, Sala sala, Butaca butaca) {
        this.cliente = cliente;
        this.sala = sala;
        this.butaca = butaca;
    }

    public String getCliente() {
        return cliente;
    }

    public Sala getSala() {
        return sala;
    }

    public Butaca getButaca() {
        return butaca;
    }

    @Override
    public String toString() {
        return "Película: " + sala.getPelicula() + "\nSala: " + sala.getNumeroSala() + "\nButaca: " + butaca;
    }
}
