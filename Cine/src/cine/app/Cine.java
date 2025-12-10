package cine.app;

import cine.controlador.ConfirmacionController;
import cine.modelo.DatosCine;
import cine.persistencia.PersistenciaDatos;
import cine.vista.LoginView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Cine extends Application {
    DatosCine datos;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        datos = PersistenciaDatos.cargar();
        
        LoginView vista = new LoginView(primaryStage, datos);
        primaryStage.setScene(new Scene(vista));
        
        primaryStage.setOnCloseRequest(e -> {
            e.consume(); // Evito que el programa se cierre automáticamente
            PersistenciaDatos.guardar(datos);
            ConfirmacionController.solicitarCierre(primaryStage, datos, primaryStage.getScene(), primaryStage.getTitle());
        });
        primaryStage.show();
    }
}
