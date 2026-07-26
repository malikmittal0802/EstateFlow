module com.example.estateflow {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jakarta.mail;
    requires java.sql;
    requires mysql.connector.j;
    requires io.github.cdimascio.dotenv.java;
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;
    requires com.github.librepdf.openpdf;
    requires javafx.swing;
    requires org.controlsfx.controls;

    opens com.example.estateflow to javafx.fxml;
    exports com.example.estateflow;

    opens Controller to javafx.fxml;
    exports Controller;

    opens BeanClasses to javafx.fxml;
    exports BeanClasses;
}