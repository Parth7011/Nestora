package Login;

import Utils.WindowManager;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import jdbcc.DatabaseConnection;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnLogin;

    @FXML
    private ImageView imgLogo;

    @FXML
    private ImageView imgPrev1;

    @FXML
    private TextField txtPass;

    @FXML
    private TextField txtUser;

    Connection con;

    @FXML
    void doLogin(ActionEvent event) {

        String username = txtUser.getText().trim();
        String password = txtPass.getText().trim();

        try {

            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?");

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Login");
                alert.setHeaderText(null);
                alert.setContentText("Login Successful");
                alert.showAndWait();

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/DashBoardV/DashBoardView.fxml"));

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) btnLogin.getScene().getWindow();

                stage.setScene(scene);
                stage.setTitle(WindowManager.APP_NAME);
                stage.show();

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login");
                alert.setHeaderText(null);
                alert.setContentText("Invalid Username or Password");
                alert.showAndWait();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @FXML
    void initialize() {

        con = DatabaseConnection.doConnection();

        txtPass.setOnAction(e -> btnLogin.fire());

    }

}
