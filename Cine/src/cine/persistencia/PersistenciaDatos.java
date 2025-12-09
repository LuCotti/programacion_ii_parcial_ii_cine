package cine.persistencia;

import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Entrada;
import cine.modelo.Sala;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PersistenciaDatos {
    public static final String ARCHIVO = "cine.ser";
    
    public static void guardar(DatosCine datos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(datos);
        } catch (IOException ioe) {
            System.out.println("Error guardando datos: " + ioe.getMessage());
        }
    }
    
    public static DatosCine cargar() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            HashMap<String, Cliente> clientes = new HashMap<>();
            List<Sala> salas = new ArrayList<>();
            List<Entrada> entradas = new ArrayList<>();
            
            salas.add(new Sala(salas.size() + 1, "F1 La Película"));
            salas.add(new Sala(salas.size() + 1, "Lilo y Stitch"));
            salas.add(new Sala(salas.size() + 1, "Jurassic World Renace"));
            salas.add(new Sala(salas.size() + 1, "Superman"));
            
            return new DatosCine(clientes, salas, entradas);
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (DatosCine) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error cargando datos: " + e.getMessage());
            HashMap<String, Cliente> clientes = new HashMap<>();
            List<Sala> salas = new ArrayList<>();
            List<Entrada> entradas = new ArrayList<>();
            
            salas.add(new Sala(salas.size() + 1, "F1 La Película"));
            salas.add(new Sala(salas.size() + 1, "Lilo y Stitch"));
            salas.add(new Sala(salas.size() + 1, "Jurassic World Renace"));
            salas.add(new Sala(salas.size() + 1, "Superman"));
            
            return new DatosCine(clientes, salas, entradas);
        }
    }
}
