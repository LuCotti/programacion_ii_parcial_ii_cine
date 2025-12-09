package cine.controlador;

import cine.modelo.Butaca;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.modelo.Entrada;
import cine.modelo.Sala;
import cine.vista.ConfirmacionView;
import cine.vista.SalaView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class ButacaController {
    public static void seleccionarButaca(Stage stage, DatosCine datos, Sala sala, Cliente cliente, Butaca butaca) {
        if (butaca.estaLibre()) {
            ConfirmacionView confirmacion = new ConfirmacionView(stage, datos, sala, cliente, butaca);
            stage.setScene(new Scene(confirmacion));
        } else {
            String reservadaPor = "";
            for (Entrada e : datos.getEntradas()) {
                if (e.getButaca().equals(butaca)) reservadaPor = e.getCliente();
            }
            
            Alert alerta = new Alert(Alert.AlertType.INFORMATION, "La butaca seleccionada ya se encuentra reservada por " + (cliente.getNombre().equals(reservadaPor) ? "usted" : reservadaPor));
            alerta.setTitle("No se puede reservar");
            alerta.showAndWait();
        }
    }
    
    public static void volver(Stage stage, DatosCine datos, Cliente cliente) {
        SalaView vista = new SalaView(stage, datos, cliente);
        stage.setScene(new Scene(vista));
    }
}
