module rail.stream.vision {

    exports rail.stream.vision;

    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires javafx.base;
    requires picocontainer;

    opens rail.stream.vision to javafx.fxml, picocontainer;
    opens rail.stream.vision.controllers to javafx.fxml,picocontainer;
    opens rail.stream.vision.config to picocontainer;
}
