package rail.stream;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import rail.stream.controllers.PrimaryController;

import java.io.IOException;


public class DeviewApp extends Application {

    @Override
    public void start(Stage stage) throws IOException { 

        // TODO: Add try -> catch IOException for  "Parent loadedSceneParts = fxmlLoader.load();"

        FXMLLoader fxmlLoader = getFXMLLoader("/rail/stream/views/primary");

        Parent mainScenElements = fxmlLoader.load();

        PrimaryController controller = fxmlLoader.getController();

        controller.setFirstSensorPlaceLabel("Техникум (1361 км)"); // -- Required: Dinamic info (Mockup)
        controller.setSecondSensorPlaceLabel("Звездочка (1401 км)"); // -- Required: Dinamic info (Mockup)

        controller.setFirstSensorDateTimeLabel("0-0-0 00:00:00"); // -- Required: Dinamic info (Mockup)
        controller.setFirstSensorWheelLabel("145"); // -- Required: Dinamic info (Mockup)
        controller.setFirstSensorSpeedLabel("24.52"); // -- Required: Dinamic info (Mockup)

        controller.setSecondSensorDateTimeLabel("2025-12-10 14:23:43");// -- Required: Dinamic info (Mockup)
        controller.setSecondSensorWheelLabel("145");// -- Required: Dinamic info (Mockup)
        controller.setSecondSensorSpeedLabel("24.52");// -- Required: Dinamic info (Mockup)

        //TODO: Implements warning messages
        controller.setWarningFieldLabel("!!Warn!!"); // -- In dependence: Dinamic info (Mockup)

        controller.setTrainsNumberLabel("1");// -- Required: Dinamic info (Mockup)
        controller.setTrainsLengthLabel("485");// -- Required: Dinamic info (Mockup)

        // TODO: Implement Average speed calculator
        controller.setAverageSpeedTrainsLabel("18.25"); // -- Required: Dinamic info (Mockup)

        Scene scene = getScene(mainScenElements, 1024, 700); // -- Задает размер главного окна

        stage.setScene(scene);

        stage.show();

        System.out.println("Show !!");
    }


    private FXMLLoader getFXMLLoader(String fxml){
        return new FXMLLoader(DeviewApp.class.getResource(fxml + ".fxml"));
    }

    private Scene getScene(Parent sceneElements, int widthScene, int heightScene){
        return new Scene(sceneElements, widthScene, heightScene);
    }

    public static void main(String[] args) {
        launch(DeviewApp.class); // --Start JavaFX application
    }

}