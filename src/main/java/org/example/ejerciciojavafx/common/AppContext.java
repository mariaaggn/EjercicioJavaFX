package org.example.ejerciciojavafx.common;

import javafx.collections.FXCollections;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;

public class AppContext {

    private static final AppContext INSTANCE = new AppContext();

    private final ObservableMap<String, Object> datos = FXCollections.observableHashMap();

    private AppContext() {
        datos.addListener((MapChangeListener<String, Object>) change -> {
            System.out.println("Objeto cambiados -> "+change.getKey());
        });
    }

    /**
     * Devuelve la instancia única del contexto de la aplicación.
     *
     * @return la instancia de {@code AppContext}
     */
    public static AppContext getInstance() {
        return INSTANCE;
    }

    /**
     * Devuelve el mapa observable con todos los datos compartidos.
     *
     * @return mapa de datos del contexto
     */
    public ObservableMap<String, Object> getDatos() {
        return datos;
    }

    /**
     * Obtiene el valor asociado a una clave.
     *
     * @param key clave del dato
     * @return el valor asociado o {@code null} si no existe
     */
    public Object get(String key) {
        return datos.get(key);
    }

    /**
     * Guarda un valor en el contexto asociado a la clave indicada.
     *
     * @param key   clave del dato
     * @param value valor a guardar
     */
    public void put(String key, Object value) {
        datos.put(key, value);
    }
}