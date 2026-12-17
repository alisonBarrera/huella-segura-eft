module cl.huellasegura {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.huellasegura.app to javafx.graphics;
    opens cl.huellasegura.controller to javafx.fxml;
    opens cl.huellasegura.model to javafx.base;

    exports cl.huellasegura.app;
}
