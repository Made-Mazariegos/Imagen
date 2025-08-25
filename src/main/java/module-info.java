module com.madesystems.imagen {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires javafx.graphics;

    opens com.madesystems.imagen to javafx.fxml;
    exports com.madesystems.imagen;
    exports com.madesystems.imagen.controller;
    opens com.madesystems.imagen.controller to javafx.fxml;
}