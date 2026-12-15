package org.example.ejerciciojavafx.controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

        ObservableList<Vehiculo> vehiculos = (ObservableList<Vehiculo>) AppContext.getInstance().get("vehiculos");
        tblListadoVehiculos.setItems(vehiculos);
    }
}