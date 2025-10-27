package com.gestordelicias.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.stereotype.Component;

@Component
public class PrincipalController {

    private void abrirVentana(String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/" + fxml));
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML private void abrirInsumos() { abrirVentana("insumos.fxml", "Gestión de Insumos"); }
    @FXML private void abrirPedidos() { abrirVentana("pedidos.fxml", "Gestión de Pedidos"); }
    @FXML private void abrirMovimientos() { abrirVentana("movimientos.fxml", "Movimientos de Inventario"); }
    @FXML private void abrirReportes() { abrirVentana("reportes.fxml", "Reportes de Inventario"); }
}
