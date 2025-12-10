package cine.controlador;

import cine.modelo.Butaca;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Entrada;
import cine.modelo.Sala;
import cine.persistencia.PersistenciaDatos;
import cine.vista.ButacaView;
import cine.vista.ConfirmacionView;
import cine.vista.LoginView;
import cine.vista.SalaView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class ConfirmacionController {
    public static void confirmarReserva(Stage stage, DatosCine datos, Sala sala, Cliente cliente, Butaca butaca) {
        butaca.reservar();
        datos.getEntradas().add(new Entrada(cliente.getNombre(), sala, butaca));
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, "¡Butaca reservada con éxito!");
        alerta.setTitle("Reserva exitosa");
        alerta.showAndWait();

        ButacaView vista = new ButacaView(stage, datos, sala, cliente);
        stage.setScene(new Scene(vista, 1000, 500));
    }
    
    public static void irAButacaView(Stage stage, DatosCine datos, Sala sala, Cliente cliente) {
        ButacaView vista = new ButacaView(stage, datos, sala, cliente);
        stage.setScene(new Scene(vista, 1000, 500));
    }
    
    public static void irASalaView(Stage stage, DatosCine datos, Cliente cliente) {
        SalaView vista = new SalaView(stage, datos, cliente);
        stage.setScene(new Scene(vista));
    }
    
    public static void irALoginView(Stage stage, DatosCine datos) {
        LoginView vista = new LoginView(stage, datos);
        stage.setScene(new Scene(vista));
    }
    
    public static void solicitarCierre(Stage stage, DatosCine datos, Scene escenaAnterior, String tituloAnterior) {
        ConfirmacionView vista = new ConfirmacionView(stage, datos, escenaAnterior, tituloAnterior);
        stage.setScene(new Scene(vista));
    }
    
    public static void cerrarPrograma(Stage stage, DatosCine datos) {
        PersistenciaDatos.guardar(datos);
        stage.close();
    }
    
    public static void volverAAnterior(Stage stage, Scene escenaAnterior, String tituloAnterior) {
        stage.setTitle(tituloAnterior);
        stage.setScene(escenaAnterior);
    }
}
