package cine.vista;

import cine.controlador.ConfirmacionController;
import cine.controlador.LoginController;
import cine.modelo.Cliente;
import cine.modelo.DatosCine;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView extends VBox {
    public LoginView(Stage stage, DatosCine datos) {
        setSpacing(10);
        setPadding(new javafx.geometry.Insets(20));
        stage.setWidth(350);
        stage.setTitle("Cine Cotti - Inicio de Sesión");
        
        Label lblNombre = new Label("Nombre: ");
        TextField campoNombre = new TextField();
        Label lblEmail = new Label("Email: ");
        TextField campoEmail = new TextField();
        Label lblContrasenia = new Label("Contraseña: ");
        PasswordField campoContrasenia = new PasswordField();
        Button btnIngresar = new Button("Ingresar");
        Button btnRegistrarse = new Button("Registrarse");
        Button btnSalir = new Button("Salir");
        Label mensaje = new Label();
        
        btnIngresar.setOnAction(e -> {
            String email = campoEmail.getText();
            String contrasenia = campoContrasenia.getText();
            Cliente cliente = datos.getClientes().get(email);
            
            LoginController.ingresar(stage, datos, email, contrasenia, cliente);
        });
        
        btnRegistrarse.setOnAction(e -> {
            String nombre = campoNombre.getText();
            String email = campoEmail.getText();
            String contrasenia = campoContrasenia.getText();
            Cliente cliente = datos.getClientes().get(email);
            
            LoginController.registrarUsuario(stage, datos, nombre, email, contrasenia, cliente);
        });
        
        btnSalir.setOnAction(e -> {
            ConfirmacionController.solicitarCierre(stage, datos, stage.getScene(), stage.getTitle());
        });
        
        getChildren().addAll(lblNombre, campoNombre, lblEmail, campoEmail, lblContrasenia, campoContrasenia, btnIngresar, btnRegistrarse, btnSalir, mensaje);
    }
}
