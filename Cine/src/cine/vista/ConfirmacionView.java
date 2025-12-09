package cine.vista;

import cine.controlador.ConfirmacionController;
import cine.modelo.Butaca;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Sala;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ConfirmacionView extends VBox {
//    public <T> ConfirmacionView(Stage stage, T vista, DatosCine datos, Sala sala, Cliente cliente, Butaca butaca) {
//        setSpacing(15);
//        setPadding(new javafx.geometry.Insets(20));
//        stage.setTitle("Confirmación");
//        
//        if (vista instanceof LoginView) {
//            Label lblConfirmacion = new Label("¿Está seguro que desea cerrar el programa?");
//            Button btnAceptar = new Button("Aceptar");
//            Button btnCancelar = new Button("Cancelar");
//
//            btnAceptar.setOnAction(e -> {
//                ConfirmacionController.cerrarPrograma(stage, datos);
//            });
//
//            btnCancelar.setOnAction(e -> {
//                ConfirmacionController.irALoginView(stage, datos);
//            });
//            
//            getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
//        } else if (vista instanceof SalaView) {
//            Label lblConfirmacion = new Label("¿Está seguro que desea cerrar cerrar la sesión?");
//            Button btnAceptar = new Button("Aceptar");
//            Button btnCancelar = new Button("Cancelar");
//
//            btnAceptar.setOnAction(e -> {
//                ConfirmacionController.irALoginView(stage, datos);
//            });
//
//            btnCancelar.setOnAction(e -> {
//                ConfirmacionController.irASalaView(stage, datos, cliente);
//            });
//            
//            getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
//        } else if (vista instanceof ButacaView) {
//            Label lblConfirmacion = new Label("¿Está seguro que desea reservar la butaca Nº " + butaca + "?");
//            Button btnAceptar = new Button("Aceptar");
//            Button btnCancelar = new Button("Cancelar");
//
//            btnAceptar.setOnAction(e -> {
//                ConfirmacionController.confirmarReserva(stage, datos, sala, cliente, butaca);
//            });
//
//            btnCancelar.setOnAction(e -> {
//                ConfirmacionController.irAButacaView(stage, datos, sala, cliente);
//            });
//            
//            getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
//        } else {
//            Alert alerta = new Alert(AlertType.INFORMATION, "Tipo de vista inválida.");
//            alerta.showAndWait();
//            stage.close();
//        }
//    }
    
    
    
    
    
    
    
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
    
    public /*<T> */ConfirmacionView(Stage stage, DatosCine datos/*, T vista*/) {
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
            ConfirmacionController.irALoginView(stage, datos);
        });
        
        getChildren().addAll(lblConfirmacion, btnAceptar, btnCancelar);
    }
}
