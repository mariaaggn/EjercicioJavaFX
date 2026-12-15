package org.example.ejerciciojavafx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import org.example.ejerciciojavafx.common.AppContext;
import org.example.ejerciciojavafx.common.SceneNavigator;
import org.example.ejerciciojavafx.models.Reparacion;
import org.example.ejerciciojavafx.models.Vehiculo;

import java.io.IOException;
import java.time.LocalDate;

public class Aplication extends Application {

    /**
     * Punto de entrada de la aplicación JavaFX. Carga los datos iniciales de vehículos,
     * los registra en el {@link AppContext} y muestra la vista del listado de vehículos.
     *
     * @param stage ventana principal proporcionada por JavaFX
     * @throws IOException si ocurre un error al cargar la vista
     */
    @Override
    public void start(Stage stage) throws IOException {
        ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();
        loadData(vehiculos);
        AppContext.getInstance().put("vehiculos", vehiculos);

        SceneNavigator.setStage(stage);
        SceneNavigator.navigateTo("vehiculo-view.fxml","Listado de vehículos");
        stage.show();
    }

    /**
     * Añade a la lista un conjunto de vehículos de ejemplo.
     *
     * @param vehiculos lista observable en la que se insertan los vehículos
     */
    private void loadData(ObservableList<Vehiculo> vehiculos) {
        Vehiculo v1 = createVehiculo("1234ABC", "Turismo", "600111222", "Ana López", LocalDate.now());
        v1.getReparaciones().add(createReparacion(LocalDate.now(), "Cambio de frenos", 120.0));
        v1.getReparaciones().add(createReparacion(LocalDate.now(), "Cambio de aceite", 45.5));

        Vehiculo v2 = createVehiculo("5678DEF", "Moto", "600333444", "Juan Pérez", LocalDate.now());
        v2.getReparaciones().add(createReparacion(LocalDate.now(), "Rueda trasera", 80.0));

        Vehiculo v3 = createVehiculo("9012GHI", "Furgoneta", "600555666", "Marta Ruiz", LocalDate.now());

        vehiculos.add(v1);
        vehiculos.add(v2);
        vehiculos.add(v3);
    }

    /**
     * Crea un nuevo vehículo con los datos indicados.
     *
     * @param matricula   matrícula del vehículo
     * @param tipo        tipo de vehículo (turismo, moto, furgoneta...)
     * @param telefono    teléfono de contacto del propietario
     * @param propietario nombre del propietario
     * @param fecha       fecha asociada al vehículo
     * @return el vehículo creado
     */
    private Vehiculo createVehiculo(String matricula, String tipo, String telefono, String propietario, LocalDate fecha) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setMatricula(matricula);
        vehiculo.setTipo(tipo);
        vehiculo.setTelefono(telefono);
        vehiculo.setPropietario(propietario);
        vehiculo.setFecha(fecha);
        return vehiculo;
    }

    private Reparacion createReparacion(LocalDate fecha, String motivo, Double importe) {
        Reparacion reparacion = new Reparacion();
        reparacion.setFecha(fecha);
        reparacion.setMotivo(motivo);
        reparacion.setImporte(importe);
        return reparacion;
    }
}