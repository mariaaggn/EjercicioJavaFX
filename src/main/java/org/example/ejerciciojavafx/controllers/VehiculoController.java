package org.example.ejerciciojavafx.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.ejerciciojavafx.common.AppContext;
import org.example.ejerciciojavafx.common.SceneNavigator;
import org.example.ejerciciojavafx.models.Reparacion;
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
    @FXML
    private Button btnEliminar;
    @FXML
    private Label lblFurgonetas;
    @FXML
    private Label lblTurismos;
    @FXML
    private Label lblMotos;
    @FXML
    private Label lblTotal;
    @FXML
    private Button btnReparaciones;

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
        actualizarResumen();
    }

    @FXML
    public void eliminar(ActionEvent actionEvent) {
        Vehiculo vehiculo = tblListadoVehiculos.getSelectionModel().getSelectedItem();

        if (vehiculo == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("Error");
            alert.setContentText("Selecciona un vehículo para eliminar");
            alert.showAndWait();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(null);
        alert.setTitle("Borrando...");
        alert.setContentText("¿Desea borrar el vehículo " + vehiculo.getMatricula() + "?");

        ButtonType okButton = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
        alert.getButtonTypes().setAll(okButton, noButton);
        var result = alert.showAndWait();

        if (result.isPresent() && result.get() == okButton) {
            vehiculos.remove(vehiculo);
            actualizarResumen();
            filter();
        }
    }

    @Deprecated
    public void nuevo(ActionEvent actionEvent) {
        SceneNavigator.navigateTo("vehiculo-form-view.fxml","Alta de vehículo");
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

    private void actualizarResumen() {
        int turismos = 0;
        int furgonetas = 0;
        int motos = 0;
        double total = 0;

        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getTipo().equals("Turismo")) {
                turismos++;
            } else if (vehiculo.getTipo().equals("Furgoneta")) {
                furgonetas++;
            } else if (vehiculo.getTipo().equals("Moto")) {
                motos++;
            }

            for (Reparacion reparacion : vehiculo.getReparaciones()) {
                total += reparacion.getImporte();
            }
        }

        lblTurismos.setText("Turismos: " + turismos);
        lblFurgonetas.setText("Furgonetas: " + furgonetas);
        lblMotos.setText("Motos: " + motos);
        lblTotal.setText("Total facturado: " + String.format("%.2f €", total));
    }

    @FXML
    public void mover(ActionEvent actionEvent) {
        SceneNavigator.navigateTo("vehiculo-form-view.fxml","Alta de vehículo");
    }
}