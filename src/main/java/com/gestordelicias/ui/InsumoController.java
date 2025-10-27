package com.gestordelicias.ui;

import com.gestordelicias.model.Insumo;
import com.gestordelicias.repository.InsumoRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InsumoController {

    @Autowired
    private InsumoRepository insumoRepository;

    @FXML private TextField txtNombre, txtCantidadActual, txtCantidadMinima;
    @FXML private TableView<Insumo> tablaInsumos;
    @FXML private TableColumn<Insumo, String> colNombre;
    @FXML private TableColumn<Insumo, Double> colCantidadActual, colCantidadMinima;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNombre()));
        colCantidadActual.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getCantidadactual()));
        colCantidadMinima.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getCantidadminima()));
        cargar();
    }

    private void cargar() {
        tablaInsumos.setItems(FXCollections.observableArrayList(insumoRepository.findAll()));
    }

    @FXML
    private void guardar() {
        try {
            Insumo i = new Insumo();
            i.setNombre(txtNombre.getText());
            i.setCantidadactual(Double.parseDouble(txtCantidadActual.getText()));
            i.setCantidadminima(Double.parseDouble(txtCantidadMinima.getText()));
            insumoRepository.save(i);
            cargar();
            limpiar();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error al guardar el insumo").showAndWait();
        }
    }

    private void limpiar() {
        txtNombre.clear();
        txtCantidadActual.clear();
        txtCantidadMinima.clear();
    }
}
