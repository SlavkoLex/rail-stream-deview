package rail.stream.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class PrimaryController {

    @FXML private Label firstSensorPlaceLabel;
    @FXML private Label secondSensorPlaceLabel;


    @FXML private Label firstSensorDateTimeLabel;
    @FXML private Label firstSensorWheelLabel;
    @FXML private Label firstSensorSpeedLabel;


    @FXML private Label secondSensorDateTimeLabel;
    @FXML private Label secondSensorWheelLabel;
    @FXML private Label secondSensorSpeedLabel;

    @FXML private Label warningFieldLabel;


    @FXML private Label trainsNumberLabel;
    @FXML private Label trainsLengthLabel;
    @FXML private Label averageSpeedTrainsLabel;

    
    @FXML
    public void setFirstSensorPlaceLabel(String sensorPlace){
        firstSensorPlaceLabel.setText(sensorPlace);
    }

    @FXML
    public void setSecondSensorPlaceLabel(String sensorPlace){
        secondSensorPlaceLabel.setText(sensorPlace);
    }

    @FXML
    public void setFirstSensorDateTimeLabel(String dateTimeInfo){
        firstSensorDateTimeLabel.setText(dateTimeInfo);
    }

    @FXML
    public void setFirstSensorWheelLabel(String wheelInfo){
        firstSensorWheelLabel.setText(wheelInfo);
    }

    @FXML
    public void setFirstSensorSpeedLabel(String speedInfo){
        firstSensorSpeedLabel.setText(speedInfo);
    }

    @FXML
    public void setSecondSensorDateTimeLabel(String dateTimeInfo){
        secondSensorDateTimeLabel.setText(dateTimeInfo);
    }

    @FXML
    public void setSecondSensorWheelLabel(String wheelInfo){
        secondSensorWheelLabel.setText(wheelInfo);
    }

    @FXML
    public void setSecondSensorSpeedLabel(String speedInfo){
        secondSensorSpeedLabel.setText(speedInfo);
    }

    @FXML
    public void setWarningFieldLabel(String warningInfo){
        warningFieldLabel.setText(warningInfo);
    }

    @FXML
    public void setTrainsNumberLabel(String trainsNumberInfo){
        trainsNumberLabel.setText(trainsNumberInfo);
    }

    @FXML
    public void setTrainsLengthLabel(String trainsLengthInfo){
        trainsLengthLabel.setText(trainsLengthInfo);
    }

    @FXML
    public void setAverageSpeedTrainsLabel(String averageSpeedInfo){
        averageSpeedTrainsLabel.setText(averageSpeedInfo);
    }
 
}
