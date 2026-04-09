module com.example.catalogolibrosintegradora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.catalogolibrosintegradora to javafx.fxml;
    exports com.example.catalogolibrosintegradora;
}