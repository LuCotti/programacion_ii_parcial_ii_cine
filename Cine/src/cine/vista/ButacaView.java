package cine.vista;

import cine.controlador.ButacaController;
import cine.modelo.Butaca;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Sala;
import javafx.geometry.HPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ButacaView extends GridPane {
    public ButacaView(Stage stage, DatosCine datos, Sala sala, Cliente cliente) {
        stage.setWidth(900);
        stage.setHeight(600);
        setHgap(20);
        setVgap(20);
        setPadding(new javafx.geometry.Insets(20));
        stage.setTitle("Cine Cotti - Sala " + sala.getNumeroSala() + " - Butacas");
        
        for (int i = 0; i < sala.getButacas().length; i++) {
            for (int j = 0; j < sala.getButacas()[i].length; j++) {
                Butaca butaca = sala.getButacas()[i][j];
                Button btnButaca = new Button(butaca + "\n" + (butaca.estaLibre() ? "Libre" : "Reservada"));
                btnButaca.setTextFill(butaca.estaLibre() ? Color.BLUE : Color.RED);
                btnButaca.setStyle("-fx-alignment: center; -fx-text-alignment: center; -fx-wrap-text: true;"); // Todo el texto de los botones queda alineado al centro
                btnButaca.setOnAction(e -> {
                    ButacaController.seleccionarButaca(stage, datos, sala, cliente, butaca);
                });
                
                add(btnButaca, i, j);
                GridPane.setHalignment(btnButaca, HPos.CENTER); // Todos los botones se alinean al centro de su columna
            }
            if (i == (sala.getButacas().length - 1)) {
                Label mensaje = new Label("Haga click sobre una butaca para reservarla.");
                Button btnVolver = new Button("Volver");
                
                btnVolver.setOnAction(e -> {
                    ButacaController.volver(stage, datos, cliente);
                });
                
                add(mensaje, (i + 1), 0);
                add(btnVolver, (i + 2), 0);
            }
        }
    }
}
