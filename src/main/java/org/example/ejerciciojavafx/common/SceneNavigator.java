package org.example.ejerciciojavafx.common;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.ejerciciojavafx.Aplication;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;

    /**
     * Establece la ventana principal sobre la que se realizará la navegación.
     *
     * @param stage ventana principal de la aplicación
     */
    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    /**
     * Carga la vista FXML indicada y la muestra en la ventana principal.
     *
     * @param fxml  nombre del fichero FXML dentro de la carpeta {@code views}
     * @param title título que se mostrará en la ventana
     * @throws RuntimeException si ocurre un error al cargar la vista
     */
    public static void navigateTo(String fxml,String title){
        FXMLLoader fxmlLoader = new FXMLLoader(Aplication.class.getResource("views/"+fxml));
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}