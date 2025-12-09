package cine.modelo;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

public class DatosCine implements Serializable {
    private final HashMap<String, Cliente> clientes;
    private final List<Sala> salas;
    private final List<Entrada> entradas;

    public DatosCine(HashMap<String, Cliente> clientes, List<Sala> salas, List<Entrada> entradas) {
        this.clientes = clientes;
        this.entradas = entradas;
        this.salas = salas;
    }

    public HashMap<String, Cliente> getClientes() {
        return clientes;
    }

    public List<Sala> getSalas() {
        return salas;
    }
    
    public List<Entrada> getEntradas() {
        return entradas;
    }
}
