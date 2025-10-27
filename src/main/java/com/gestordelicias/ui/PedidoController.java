package com.gestordelicias.ui;

import com.gestordelicias.model.*;
import com.gestordelicias.repository.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class PedidoController {

    @Autowired private PedidoRepository pedidoRepo;
    @Autowired private DetallePedidoRepository detalleRepo;
    @Autowired private TerceroRepository terceroRepo;
    @Autowired private InsumoRepository insumoRepo;

    @FXML private ComboBox<Tercero> cbProveedor;
    @FXML private ComboBox<Insumo> cbInsumo;
    @FXML private TextField txtCantidad;
    @FXML private ListView<String> lvDetalles;
    private final List<DetallePedido> detalles = new ArrayList<>();

    @FXML
    public void initialize() {
        cbProveedor.setItems(FXCollections.observableArrayList(terceroRepo.findAll()));
        cbInsumo.setItems(FXCollections.observableArrayList(insumoRepo.findAll()));
    }

    @FXML
    private void agregarDetalle() {
        if (cbInsumo.getValue() == null || txtCantidad.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Seleccione insumo y cantidad").showAndWait();
            return;
        }
        try {
            double qty = Double.parseDouble(txtCantidad.getText());
            DetallePedido dp = new DetallePedido();
            dp.setInsumo(cbInsumo.getValue());
            dp.setCantidadsolicitada(qty);
            detalles.add(dp);
            lvDetalles.getItems().add(cbInsumo.getValue().getNombre() + " x " + qty);
            txtCantidad.clear();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Cantidad inválida").showAndWait();
        }
    }

    @FXML
    private void guardarPedido() {
        if (cbProveedor.getValue() == null || detalles.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Seleccione proveedor y agregue insumos").showAndWait();
            return;
        }

        Pedido pedido = new Pedido();
        pedido.setTercero(cbProveedor.getValue());
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstadopedido("Pendiente");
        Pedido guardado = pedidoRepo.save(pedido);

        for (DetallePedido d : detalles) {
            d.setPedido(guardado);
            detalleRepo.save(d);
        }

        new Alert(Alert.AlertType.INFORMATION, "Pedido guardado correctamente").showAndWait();
        detalles.clear();
        lvDetalles.getItems().clear();
    }
}
