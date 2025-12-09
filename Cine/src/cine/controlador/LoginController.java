package cine.controlador;

import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import cine.persistencia.PersistenciaDatos;
import cine.vista.ConfirmacionView;
import cine.vista.SalaView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class LoginController {
    public static void ingresar(Stage stage, DatosCine datos, String email, String contrasenia, Cliente cliente) {
        if (cliente != null && cliente.validarContrasenia(contrasenia)) {
            SalaView vista = new SalaView(stage, datos, cliente);
            stage.setScene(new Scene(vista));
        } else {
            Alert alerta = new Alert(AlertType.INFORMATION, "Email o Contraseña incorrectos, o usuario no registrado.");
            alerta.setTitle("Error al ingresar");
            alerta.showAndWait();
        }
    }
    
    public static void registrarUsuario(Stage stage, DatosCine datos, String nombre, String email, String contrasenia, Cliente cliente) {
        if (cliente == null) {
            if (nombre.isEmpty() || email.isEmpty() || contrasenia.isEmpty()) {
                Alert alerta = new Alert(AlertType.INFORMATION, "Por favor ingrese todos los datos");
                alerta.setTitle("Error al registrar");
                alerta.showAndWait();
            } else {
                datos.getClientes().put(email, new Cliente(nombre, contrasenia));
                PersistenciaDatos.guardar(datos);
                Alert alerta = new Alert(AlertType.INFORMATION, "¡Usted se ha registrado exitosamente!\nIngrese con su email y contraseña.");
                alerta.showAndWait();
            }
        } else {
            Alert alerta = new Alert(AlertType.INFORMATION, "Ya existe un usuario con el email ingresado.");
            alerta.setTitle("Error al registrar");
            alerta.showAndWait();
        }
    }
    
    public static void salir(Stage stage, DatosCine datos) {
        ConfirmacionView vista = new ConfirmacionView(stage, datos);
        stage.setScene(new Scene(vista));
    }
}
