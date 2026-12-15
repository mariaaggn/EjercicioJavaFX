package org.example.ejerciciojavafx.controllers;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import org.example.ejerciciojavafx.common.AppContext;
import org.example.ejerciciojavafx.common.SceneNavigator;
import org.example.ejerciciojavafx.models.Vehiculo;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class VehiculoFormController implements Initializable {

    @FXML
    private TextField txtMatricula;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtPropietario;
    @FXML
    private TextField txttelefono;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cmbTipo.getItems().addAll("Turismo", "Furgoneta", "Moto");
    }

    @FXML
    public void guardar(ActionEvent actionEvent) {
        if (hasEmptyFields()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("Error");
            alert.setContentText("La matrícula, el tipo y el propietario son obligatorios");
            alert.showAndWait();
            return;
        }

        if (!isValidPhone()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("Error");
            alert.setContentText("El teléfono solo puede contener números");
            alert.showAndWait();
            return;
        }

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setMatricula(txtMatricula.getText());
        vehiculo.setTipo(cmbTipo.getValue());
        vehiculo.setPropietario(txtPropietario.getText());
        vehiculo.setTelefono(txttelefono.getText());
        vehiculo.setFecha(LocalDate.now());

        ObservableList<Vehiculo> vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");
        vehiculos.add(vehiculo);

        SceneNavigator.navigateTo("vehiculo-view.fxml","Listado de vehículos");
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        SceneNavigator.navigateTo("vehiculo-view.fxml","Listado de vehículos");
    }

    private boolean hasEmptyFields() {
        return txtMatricula.getText().isBlank() || cmbTipo.getValue() == null || txtPropietario.getText().isBlank();
    }

    private boolean isValidPhone() {
        String telefono = txttelefono.getText();
        return telefono.isBlank() || telefono.matches("[0-9]+");
    }
}
