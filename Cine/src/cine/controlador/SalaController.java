package cine.controlador;

import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Entrada;
import cine.modelo.Sala;
import cine.vista.ButacaView;
import cine.vista.ConfirmacionView;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SalaController {
    public static void mostrarButacas(Stage stage, DatosCine datos, Sala sala, Cliente cliente) {
        GridPane vista = new ButacaView(stage, datos, sala, cliente);
        stage.setScene(new Scene(vista, 1000, 500));
    }
    
    public static void cerrarSesion(Stage stage, DatosCine datos, Cliente cliente) {
        ConfirmacionView vista = new ConfirmacionView(stage, datos, cliente);
        stage.setScene(new Scene(vista));
    }
    
    public static List<Entrada> obtenerResumen(DatosCine datos, Cliente cliente) {
        List<Entrada> entradas = new ArrayList<>();
        for (Entrada entrada : datos.getEntradas()) {
            if (cliente.getNombre().equals(entrada.getCliente())) {
                entradas.add(entrada);
            }
        }
        return entradas;
    }
}
