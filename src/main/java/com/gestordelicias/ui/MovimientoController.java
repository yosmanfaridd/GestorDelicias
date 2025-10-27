package com.gestordelicias.ui;

import com.gestordelicias.model.*;
import com.gestordelicias.repository.*;
import com.gestordelicias.service.MovimientoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class MovimientoController {

    @Autowired private TipoMovimientoRepository tipoRepo;
    @Autowired private TerceroRepository terceroRepo;
    @Autowired private InsumoRepository insumoRepo;
    @Autowired private MovimientoService service;

    @FXML private ComboBox<TipoMovimiento> cbTipo;
    @FXML private ComboBox<Tercero> cbTercero;
    @FXML private ComboBox<Insumo> cbInsumo;
    @FXML private TextField txtCantidad;
    @FXML private TextArea txtObs;
    @FXML private ListView<String> lvDetalles;

    private final List<DetalleMovimientoInventario> detalles = new ArrayList<>();

    @FXML
    public void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(tipoRepo.findAll()));
        cbTercero.setItems(FXCollections.observableArrayList(terceroRepo.findAll()));
        cbInsumo.setItems(FXCollections.observableArrayList(insumoRepo.findAll()));
    }

    @FXML
    private void agregar() {
        if (cbInsumo.getValue() == null || txtCantidad.getText().isEmpty()) return;
        DetalleMovimientoInventario d = new DetalleMovimientoInventario();
        d.setInsumo(cbInsumo.getValue());
        d.setCantidad(Double.parseDouble(txtCantidad.getText()));
        detalles.add(d);
        lvDetalles.getItems().add(cbInsumo.getValue().getNombre() + " x " + txtCantidad.getText());
        txtCantidad.clear();
    }

    @FXML
    private void guardar() {
        MovimientoInventario m = new MovimientoInventario();
        m.setTipomovimiento(cbTipo.getValue());
        m.setTerceroresponsable(cbTercero.getValue());
        m.setObservacion(txtObs.getText());
        m.setFecha(java.time.LocalDateTime.now());
        service.registrarMovimiento(m, detalles);
        new Alert(Alert.AlertType.INFORMATION, "Movimiento guardado correctamente").showAndWait();
        detalles.clear();
        lvDetalles.getItems().clear();
    }
}
