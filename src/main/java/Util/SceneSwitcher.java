package Util;

import com.example.estateflow.HelloApplication;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

public class SceneSwitcher
{
    public static void switchScene(String fxmlFile,String title, Event event){
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Scene scene=new Scene(fxmlLoader.load());
            Stage stage=(Stage)((Node)event.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.setMaximized(true);
//            stage.setFullScreen(true);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
