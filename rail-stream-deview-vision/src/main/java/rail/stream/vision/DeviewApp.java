package rail.stream.vision;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import rail.stream.vision.config.DeviewAppConfig;
import rail.stream.vision.config.FXMLSimpleFactory;
import rail.stream.vision.controllers.PrimaryController;

import java.io.IOException;


public class DeviewApp extends Application {

    @Override
    public void start(Stage stage) throws IOException { 

        DeviewAppConfig appConfig = DeviewAppConfig.getConfigInstance();

        FXMLSimpleFactory fxmlSimpleFactory = appConfig.getPreparedPicoContainer().getComponent(FXMLSimpleFactory.class);

// For one Scene
        fxmlSimpleFactory.setPathToSource("/rail/stream/vision/views/primary.fxml");
        FXMLLoader fxmlLoader = fxmlSimpleFactory.createView();

        Parent mainScenElements = fxmlLoader.load();

        PrimaryController controller = fxmlLoader.getController();

// -- Передать ссылку на объект контроллера классу который выполняет обновление данных 

        controller.setFirstSensorPlaceLabel("Техникум (1361 км)"); // -- Required: Dinamic info (Mockup)
        controller.setSecondSensorPlaceLabel("Звездочка (1401 км)"); // -- Required: Dinamic info (Mockup)

        controller.setFirstSensorDateTimeLabel("2025-11-15 12:09:21"); // -- Required: Dinamic info (Mockup)
        controller.setFirstSensorWheelLabel("148"); // -- Required: Dinamic info (Mockup)
        controller.setFirstSensorSpeedLabel("38.52"); // -- Required: Dinamic info (Mockup)

        controller.setSecondSensorDateTimeLabel("2025-11-15 13:12:58");// -- Required: Dinamic info (Mockup)
        controller.setSecondSensorWheelLabel("18");// -- Required: Dinamic info (Mockup)
        controller.setSecondSensorSpeedLabel("36.63");// -- Required: Dinamic info (Mockup)

        //TODO: Develop warning messages
        controller.setWarningFieldLabel("<< Предупреждений нет >>"); // -- In dependence: Dinamic info (Mockup)

        controller.setTrainsNumberLabel("1");// -- Required: Dinamic info (Mockup)
        controller.setTrainsLengthLabel("148");// -- Required: Dinamic info (Mockup)

        // TODO: Implement Average speed calculator
        controller.setAverageSpeedTrainsLabel("37.58"); // -- Required: Dinamic info (Mockup)


        Scene scene = getScene(mainScenElements, 1024, 700); // -- Задает размер главного окна

        stage.setScene(scene);

        stage.show();

        // --- Метсто обновления данных для "Сцены"
        controller.setRightArrowImage("/images/toLeftLight_2.png"); // ----------TEMP-------------


    }

    private Scene getScene(Parent sceneElements, int widthScene, int heightScene){
        return new Scene(sceneElements, widthScene, heightScene);
    }

    public static void main(String[] args) {
        launch(DeviewApp.class); // --Start JavaFX application
        
    }





}