package DashBoard;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import Utils.WindowManager;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DashBoardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView ImgAnalytics;

    @FXML
    private ImageView ImgCust;

    @FXML
    private ImageView ImgCustList;

    @FXML
    private ImageView ImgDelasHis;

    @FXML
    private ImageView ImgPropFind;

    @FXML
    private ImageView ImgProperty;

    @FXML
    private ImageView Imgdeals;

    @FXML
    private Button btnAddCustomer;

    @FXML
    private Button btnAddDeals;

    @FXML
    private Button btnAddProperty;

    @FXML
    private Button btnAnalytics;

    @FXML
    private Button btnCustList;

    @FXML
    private Button btnDealsHis;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnPropFind;

    @FXML
    void doFindProp(ActionEvent event) {

        WindowManager.openWindow(
                "Browse Property",
                "/BrowsePropertiesV/BrowsePropertiesView.fxml");
    }

    @FXML
    void doListCust(ActionEvent event) {

        WindowManager.openWindow(
                "Browse Customer",
                "/BrowseCustomerV/BrowseCustomerView.fxml");
    }

    @FXML
    void doLogout(ActionEvent event) {

        try {

            // Close all opened windows
            WindowManager.closeAllWindows();

            Parent root = FXMLLoader.load(
                    getClass().getResource("/LoginV/LoginView.fxml"));

            Stage stage = new Stage();

            stage.setTitle(WindowManager.APP_NAME);
            stage.setScene(new Scene(root));
            stage.show();

            // Close Dashboard
            ((Stage) btnLogout.getScene().getWindow()).close();

        }
        catch (Exception e) {

            e.printStackTrace();

        }

    }
    @FXML
    void doOpenCustomer(ActionEvent event) {
        WindowManager.openWindow(
                " Add Customer",
                "/CustomV/CustomView.fxml");

    }

    @FXML
    void doOpenDeals(ActionEvent event) {
        WindowManager.openWindow(
                "Make Deals",
                "/DealsV/DealsView.fxml");    }

    @FXML
    void doOpenProperty(ActionEvent event) {
        WindowManager.openWindow(
                "Add Property",
                "/PropertyV/PropertyView.fxml");
    }

    @FXML
    void doShowAnalytics(ActionEvent event) {
        WindowManager.openWindow(
                "Analytics",
                "/AnalyticsV/AnalyticsView.fxml");
    }

    @FXML
    void doShowDeals(ActionEvent event) {

        WindowManager.openWindow(
                "Browse Deals",
                "/BrowseDealsV/BrowseDealsView.fxml");
    }


    @FXML
    void initialize() {
        btnAddCustomer.sceneProperty().addListener((obs, oldScene, newScene) -> {

            if(newScene != null){

                Stage stage = (Stage)newScene.getWindow();

                stage.setOnCloseRequest(e -> {

                    WindowManager.closeAllWindows();

                });

            }

        });

    }

}
