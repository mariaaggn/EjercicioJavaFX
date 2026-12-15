package org.example.ejerciciojavafx.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.ejerciciojavafx.common.AppContext;
import org.example.ejerciciojavafx.models.Vehiculo;

import java.net.URL;
import java.util.ResourceBundle;

public class VehiculoController implements Initializable {

    @FXML
    private TableView<Vehiculo> tblListadoVehiculos;
    @FXML
    private TableColumn<Vehiculo,String> colMatricula;
    @FXML
    private TableColumn<Vehiculo,String> colTipo;
    @FXML
    private TableColumn<Vehiculo,String> colPropietario;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtBuscar;

    private ObservableList<Vehiculo> vehiculos;

    /**
     * Inicializa el controlador configurando las columnas de la tabla
     * y cargando el listado de vehículos desde el {@link AppContext}.
     *
     * @param location  ubicación usada para resolver rutas relativas, o {@code null}
     * @param resources recursos usados para localizar el objeto raíz, o {@code null}
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colMatricula.setCellValueFactory( (row)->{
            return new SimpleStringProperty(row.getValue().getMatricula());
        });
        colTipo.setCellValueFactory( (row)->{
            return new SimpleStringProperty(row.getValue().getTipo());
        });
        colPropietario.setCellValueFactory( (row)->{
            return new SimpleStringProperty(row.getValue().getPropietario());
        });

        vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");
        tblListadoVehiculos.setItems(vehiculos);

        cmbTipo.getItems().addAll("Todos", "Turismo", "Furgoneta", "Moto");

        txtBuscar.textProperty().addListener((observable, oldValue, newValue)->{
            filter();
        });
        cmbTipo.valueProperty().addListener((observable, oldValue, newValue)->{
            filter();
        });
    }
    private void filter() {
        String texto = txtBuscar.getText().toUpperCase();
        String tipo = cmbTipo.getValue();

        ObservableList<Vehiculo> resultado = FXCollections.observableArrayList();

        for (Vehiculo vehiculo : vehiculos) {
            boolean coincideMatricula = vehiculo.getMatricula().toUpperCase().contains(texto);
            boolean coincideTipo = tipo == null || tipo.equals("Todos") || vehiculo.getTipo().equals(tipo);

            if (coincideMatricula && coincideTipo) {
                resultado.add(vehiculo);
            }
        }

        tblListadoVehiculos.setItems(resultado);
    }
}