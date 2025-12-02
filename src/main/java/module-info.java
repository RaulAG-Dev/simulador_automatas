module com.simulador {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.simulador to javafx.fxml;
    opens com.simulador.controllers to javafx.fxml;

    exports com.simulador;
    exports com.simulador.controllers;
}
