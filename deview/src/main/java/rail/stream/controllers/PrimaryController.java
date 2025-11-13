package rail.stream.controllers;

import java.io.IOException;
import javafx.fxml.FXML;

import rail.stream.DeviewApp;

public class PrimaryController {

    @FXML
    private void switchToSecondary() throws IOException {
        DeviewApp.setRoot("/rail/stream/views/secondary");
    }
}
