package cine.app;

import cine.controlador.LoginController;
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
        
        LoginView login = new LoginView(primaryStage, datos);
        primaryStage.setScene(new Scene(login));
        
        primaryStage.setOnCloseRequest(e -> {
            e.consume(); // Evito que el programa se cierre automáticamente
            PersistenciaDatos.guardar(datos);
            LoginController.salir(primaryStage, datos);
        });
        primaryStage.show();
    }
}
