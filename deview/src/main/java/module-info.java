module rail.stream {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires javafx.base;
    requires picocontainer;

    opens rail.stream.controllers to javafx.fxml, picocontainer;
    exports rail.stream;
}
