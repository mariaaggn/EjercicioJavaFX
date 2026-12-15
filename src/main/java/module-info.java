module org.example.ejerciciojavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;

    opens org.example.ejerciciojavafx to javafx.fxml;
    exports org.example.ejerciciojavafx;
    exports org.example.ejerciciojavafx.models;
    opens org.example.ejerciciojavafx.models to javafx.fxml;
    exports org.example.ejerciciojavafx.controllers;
    opens org.example.ejerciciojavafx.controllers to javafx.fxml;
    exports org.example.ejerciciojavafx.common;
    opens org.example.ejerciciojavafx.common to javafx.fxml;
}