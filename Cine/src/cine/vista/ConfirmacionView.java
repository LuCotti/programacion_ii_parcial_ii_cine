package cine.vista;

import cine.controlador.ConfirmacionController;
import cine.modelo.Butaca;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Sala;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ConfirmacionView extends VBox {
    // Esta vista es llamada desde ButacaController para reservar una butaca
    public ConfirmacionView(Stage stage, DatosCine datos, Sala sala, Cliente cliente, Butaca butaca) {
        setSpacing(15);
        setPadding(new javafx.geometry.Insets(20));
        stage.setTitle("Confirmación");
        
        Label lblConfirmacion = new Label("¿Está seguro que desea reservar la butaca Nº " + butaca + "?");
        Button btnAceptar = new Button("Aceptar");
        Button btnCancelar = new Button("Cancelar");
        
        btnAceptar.setOnAction(e -> {
            ConfirmacionController.confirmarReserva(stage, datos, sala, cliente, butaca);
        });
        
        btnCancelar.setOnAction(e -> {
            ConfirmacionController.irAButacaView(stage, datos, sala, cliente);
        });
        
        getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
    }
    
    // Esta vista es llamada desde SalaController para cerrar la sesión
    public ConfirmacionView(Stage stage, DatosCine datos, Cliente cliente) {
        setSpacing(15);
        setPadding(new javafx.geometry.Insets(20));
        stage.setTitle("Confirmación");
        
        Label lblConfirmacion = new Label("¿Está seguro que desea cerrar cerrar la sesión?");
        Button btnAceptar = new Button("Aceptar");
        Button btnCancelar = new Button("Cancelar");
        
        btnAceptar.setOnAction(e -> {
            ConfirmacionController.irALoginView(stage, datos);
        });
        
        btnCancelar.setOnAction(e -> {
            ConfirmacionController.irASalaView(stage, datos, cliente);
        });
        
        getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
    }
    
    // Esta vista es llamada desde ConfirmacionController para cerrar el programa
    public ConfirmacionView(Stage stage, DatosCine datos, Scene escenaAnterior, String tituloAnterior) {
        setSpacing(15);
        setPadding(new javafx.geometry.Insets(20));
        stage.setTitle("Confirmación");
        
        Label lblConfirmacion = new Label("¿Está seguro que desea cerrar el programa?");
        Button btnAceptar = new Button("Aceptar");
        Button btnCancelar = new Button("Cancelar");
        
        btnAceptar.setOnAction(e -> {
            ConfirmacionController.cerrarPrograma(stage, datos);
        });
        
        btnCancelar.setOnAction(e -> {
            ConfirmacionController.volverAAnterior(stage, escenaAnterior, tituloAnterior);
        });
        
        getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
    }
}
