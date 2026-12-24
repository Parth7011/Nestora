package com.example.pms;

import Utils.WindowManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));


       FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/LoginV/LoginView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/CustomV/CustomView.fxml"));
    //   FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/PropertyV/PropertyView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/DealsV/DealsView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/DashBoardV/DashBoardView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/BrowseCustomerV/BrowseCustomerView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/BrowsePropertiesV/BrowsePropertiesView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/BrowseDealsV/BrowseDealsView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/AnalyticsV/AnalyticsView.fxml"));
    //    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/DashBoardV/DashBoardView.fxml"));


        Scene scene = new Scene(fxmlLoader.load(), 1019, 736);
        stage.setTitle(WindowManager.APP_NAME);
        stage.setScene(scene);
        stage.show();
    }
}
