module org.local.fx.academy {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // CRITICAL FIX: Allow JavaFX to access your Controllers
    opens org.local.fx.academy.controller to javafx.fxml;
    opens org.local.fx.academy to javafx.fxml;
    opens org.local.fx.academy.model to javafx.base;

    exports org.local.fx.academy;
}