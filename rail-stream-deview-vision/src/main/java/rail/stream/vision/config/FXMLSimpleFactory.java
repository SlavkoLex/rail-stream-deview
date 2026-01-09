package rail.stream.vision.config;

import java.net.URL;
import java.util.Optional;

import javafx.fxml.FXMLLoader;


public class FXMLSimpleFactory{

    private String pathToSource;

    public FXMLSimpleFactory(){}

    public void setPathToSource(String pathToSource){
        this.pathToSource = pathToSource;
    }

    public String getResource(){
        return pathToSource;
    }

    private boolean validateResource(URL resource){

        boolean status = false;

        // This check also excludes the possible file name option as "../examl.fxml.fxml"
        if(resource != null && resource.toString().split("\\.").length == 2){
            status = true;
        }

        return status;
    }

    private Optional<URL> getUrlResource(){

        URL resource = getClass().getResource(pathToSource);
        Optional<URL> result = Optional.empty();

        if(validateResource(resource)){
            result = Optional.of(resource);
        }

        return result; 
    }


    // WARN! It can return an empty FXMLLoader object, check the returned FXMLLoader for the need for configuration.
    public FXMLLoader createView(){

        FXMLLoader fxmlLoader = new FXMLLoader();

        if(pathToSource != null){

            Optional<URL> resourceUrl = getUrlResource();

            if(resourceUrl.isPresent()){
                fxmlLoader.setLocation(resourceUrl.get());
            }
        }

        return fxmlLoader;
    }
    
}
