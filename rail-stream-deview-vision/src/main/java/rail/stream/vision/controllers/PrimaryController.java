package rail.stream.vision.controllers;

import java.io.InputStream;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

// IMPORTANT!! Only for dynamically updated items in the "primary.fxml"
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

    @FXML private ImageView toLeftArrow;
    @FXML private ImageView toRightArrow;

    @FXML
    private void initialize(){

        // TODO: Читать из application.properties
        String pathToLeftArrow = "/images/toLeftDarkGrey.png";// ------TEMP-----------------
        String pathToRightArrow = "/images/toRightDarkGrey.png"; // ------TEMP-----------------

        setLeftArrowImage(pathToLeftArrow);
        setRightArrowImage(pathToRightArrow);

    }

    private void setPlaceholder(ImageView imageView) {
        
        double width = imageView.getFitWidth() > 0 ? imageView.getFitWidth() : 100;
        double height = imageView.getFitHeight() > 0 ? imageView.getFitHeight() : 100;
        
        imageView.setImage(null); // Очищаем изображение
        imageView.setStyle(
            String.format("-fx-background-color: linear-gradient(to bottom right, #3498db, #2c3e50);" +
                         "-fx-min-width: %f;" +
                         "-fx-min-height: %f;" +
                         "-fx-border-color: #7f8c8d;" +
                         "-fx-border-width: 1px;", 
                         width, height)
        );
    }

    private void fetchImageFromResource(ImageView imageHolder, String pathToArrowImage){

        try {
            InputStream imageStream = getClass().getResourceAsStream(pathToArrowImage);
            if (imageStream != null) {

                Image image = new Image(imageStream);

                imageHolder.setImage(image);

                System.out.println("Основное изображение установлено");

            } else {
                System.err.println("Не удалось загрузить " + pathToArrowImage);
                setPlaceholder(imageHolder);
            }
        } catch (Exception e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
            setPlaceholder(imageHolder);
        }
    }

    
    public void setLeftArrowImage(String pathToImage){
        fetchImageFromResource(toLeftArrow, pathToImage);
    }


  
    public void setRightArrowImage(String pathToImage){
        fetchImageFromResource(toRightArrow, pathToImage);
    }


    public void setFirstSensorPlaceLabel(String sensorPlace){
        firstSensorPlaceLabel.setText(sensorPlace);
    }


    public void setSecondSensorPlaceLabel(String sensorPlace){
        secondSensorPlaceLabel.setText(sensorPlace);
    }


    public void setFirstSensorDateTimeLabel(String dateTimeInfo){
        firstSensorDateTimeLabel.setText(dateTimeInfo);
    }


    public void setFirstSensorWheelLabel(String wheelInfo){
        firstSensorWheelLabel.setText(wheelInfo);
    }

 
    public void setFirstSensorSpeedLabel(String speedInfo){
        firstSensorSpeedLabel.setText(speedInfo);
    }


    public void setSecondSensorDateTimeLabel(String dateTimeInfo){
        secondSensorDateTimeLabel.setText(dateTimeInfo);
    }


    public void setSecondSensorWheelLabel(String wheelInfo){
        secondSensorWheelLabel.setText(wheelInfo);
    }


    public void setSecondSensorSpeedLabel(String speedInfo){
        secondSensorSpeedLabel.setText(speedInfo);
    }


    public void setWarningFieldLabel(String warningInfo){
        warningFieldLabel.setText(warningInfo);
    }


    public void setTrainsNumberLabel(String trainsNumberInfo){
        trainsNumberLabel.setText(trainsNumberInfo);
    }


    public void setTrainsLengthLabel(String trainsLengthInfo){
        trainsLengthLabel.setText(trainsLengthInfo);
    }


    public void setAverageSpeedTrainsLabel(String averageSpeedInfo){
        averageSpeedTrainsLabel.setText(averageSpeedInfo);
    }
 
}
