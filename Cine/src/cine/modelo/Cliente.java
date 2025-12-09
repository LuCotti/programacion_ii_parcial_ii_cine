package cine.modelo;

import java.io.Serializable;

public class Cliente implements Serializable {
    private final String nombre;
    private final String contrasenia;

    public Cliente(String nombre, String contrasenia) {
        this.nombre = nombre;
        this.contrasenia = contrasenia;
    }

    public String getNombre() {
        return nombre;
    }
    
    public boolean validarContrasenia(String entrada) {
        return this.contrasenia.equalsIgnoreCase(entrada);
    }
}
