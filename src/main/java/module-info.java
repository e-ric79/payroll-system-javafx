module com.example.payrollsystemgui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j; // ADD THIS LINE

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    opens com.example.payrollsystemgui to javafx.fxml;
    exports com.example.payrollsystemgui;
}