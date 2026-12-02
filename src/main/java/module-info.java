module org.compsci.solarpanelproject {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.compsci.solarpanelproject to javafx.fxml;
    exports org.compsci.solarpanelproject;
}