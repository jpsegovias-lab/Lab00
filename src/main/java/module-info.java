module com.ucv.lab00 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.ucv.lab00 to javafx.fxml;
    exports com.ucv.lab00;
}