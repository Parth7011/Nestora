package Utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.HashMap;

public class WindowManager {

    public static final String APP_NAME = "Nestora";

    private static HashMap<String, Stage> openWindows = new HashMap<>();

    public static void openWindow(String key, String fxmlPath){

        try{

            // Window already opened
            if(openWindows.containsKey(key)){

                Stage stage = openWindows.get(key);

                if (stage.isIconified()) {
                    stage.setIconified(false);
                }

                stage.toFront();
                stage.requestFocus();

                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    WindowManager.class.getResource(fxmlPath));

            Stage stage = new Stage();

            stage.setTitle(key);

            stage.setScene(new Scene(loader.load()));

            stage.centerOnScreen();

            openWindows.put(key, stage);

            stage.setOnCloseRequest(e -> {

                openWindows.remove(key);

            });

            stage.show();

        }
        catch(Exception e){

            e.printStackTrace();

        }

    }

    public static void closeAllWindows(){

        for(Stage stage : openWindows.values()){

            stage.close();

        }

        openWindows.clear();

    }

}
