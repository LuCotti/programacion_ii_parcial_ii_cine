package cine.vista;

import cine.controlador.SalaController;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Entrada;
import cine.modelo.Sala;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SalaView extends VBox {
    public SalaView(Stage stage, DatosCine datos, Cliente cliente) {
        stage.setHeight(1000);
        stage.setWidth(350);
        stage.setY(50);
        setSpacing(15);
        setPadding(new javafx.geometry.Insets(20));
        stage.setTitle("Cine Cotti - Salas");
        
        for (int i = 0; i < datos.getSalas().size(); i++) {
            Sala sala = datos.getSalas().get(i);
            
            Label lblSala = new Label("Sala " + sala.getNumeroSala() + ": " + sala.getPelicula());
            Button btnVerButacas = new Button("Ver butacas disponibles");
            
            btnVerButacas.setOnAction(e -> {
                SalaController.mostrarButacas(stage, datos, sala, cliente);
            });
            
            getChildren().addAll(lblSala, btnVerButacas);
        }
        
        Button btnResumen = new Button("Ver resumen de entradas compradas");
        Button btnSalir = new Button("Salir");
        VBox contenedorResumen = new VBox();
        contenedorResumen.setSpacing(20);
        
        btnResumen.setOnAction(e -> {
            contenedorResumen.getChildren().clear();
            List<Entrada> entradas = SalaController.obtenerResumen(datos, cliente);
            for (Entrada entrada : entradas) {
                Label lblResumen = new Label();
                lblResumen.setText(entrada.toString());
                contenedorResumen.getChildren().addAll(lblResumen);
            }
            if (entradas.isEmpty()) {
                Label lblResumen = new Label();
                lblResumen.setText("Usted no ha comprado entradas aún.");
                contenedorResumen.getChildren().addAll(lblResumen);
            }
        });
        
        btnSalir.setOnAction(e -> {
            SalaController.cerrarSesion(stage, datos, cliente);
        });
        
        getChildren().addAll(btnResumen, btnSalir, contenedorResumen);
    }
}
