module com.example.whislist1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.whislist1 to javafx.fxml;
    exports com.example.whislist1;
}