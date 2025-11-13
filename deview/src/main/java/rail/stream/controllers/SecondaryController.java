package rail.stream.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import rail.stream.DeviewApp;

public class SecondaryController {

    @FXML
    private void switchToPrimary() throws IOException {
        DeviewApp.setRoot("/rail/stream/views/primary");
    }
}