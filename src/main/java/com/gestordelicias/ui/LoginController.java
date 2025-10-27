package com.gestordelicias.ui;

import com.gestordelicias.model.Usuario;
import com.gestordelicias.repository.UsuarioRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @FXML private TextField txtUser;
    @FXML private PasswordField txtPassword;

    @FXML
    private void login() {
        Usuario user = usuarioRepo.findAll().stream()
                .filter(u -> u.getUsuario().equals(txtUser.getText()) && u.getPassword().equals(txtPassword.getText()))
                .findFirst().orElse(null);

        if (user == null) {
            new Alert(Alert.AlertType.ERROR, "Usuario o contraseña incorrectos").showAndWait();
        } else {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/principal.fxml"));
                Stage stage = new Stage();
                stage.setTitle("GestorDelicias - Menú Principal");
                stage.setScene(new Scene(loader.load()));
                stage.show();

                ((Stage) txtUser.getScene().getWindow()).close();  
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
