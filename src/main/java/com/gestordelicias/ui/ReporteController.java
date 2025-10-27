package com.gestordelicias.ui;

import com.gestordelicias.model.Insumo;
import com.gestordelicias.repository.InsumoRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ReporteController {

    @Autowired private InsumoRepository insumoRepo;

    @FXML private TableView<Insumo> tablaStock;
    @FXML private TableColumn<Insumo, String> colNombre;
    @FXML private TableColumn<Insumo, Double> colActual, colMinimo;
    @FXML private TextArea txtReporte;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getNombre()));
        colActual.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getCantidadactual()));
        colMinimo.setCellValueFactory(d -> new javafx.beans.property.SimpleObjectProperty<>(d.getValue().getCantidadminima()));
        cargarStock();
    }

    private void cargarStock() {
        List<Insumo> insumos = insumoRepo.findAll();
        tablaStock.setItems(FXCollections.observableArrayList(insumos));
    }

    @FXML
    private void generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE DE INVENTARIO ===\n\n");
        for (Insumo i : insumoRepo.findAll()) {
            sb.append(i.getNombre())
              .append(" → Actual: ").append(i.getCantidadactual())
              .append(", Mínimo: ").append(i.getCantidadminima()).append("\n");
        }
        txtReporte.setText(sb.toString());
    }
}
