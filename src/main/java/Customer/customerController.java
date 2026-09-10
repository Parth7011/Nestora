package Customer;

import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import jdbcc.DatabaseConnection;
import java.sql.Connection;

import javafx.stage.FileChooser;
import java.io.File;
import javafx.scene.image.Image;

public class customerController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnBrowse1;

    @FXML
    private Button btnBrowse2;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> comboType;

    @FXML
    private ImageView prev1;

    @FXML
    private ImageView prev2;

    @FXML
    private TextField txtAddr;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtMail;

    @FXML
    private TextField txtMob;

    @FXML
    private TextField txtName;

    File fileRef1;
    File fileRef2;

    @FXML
    void doBrowse1(ActionEvent event) {

        try {
            FileChooser chooser = new FileChooser();

            chooser.setTitle("Select Image");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
            );

             fileRef1 = chooser.showOpenDialog(btnBrowse1.getScene().getWindow());

            if (fileRef1 != null) {
                prev1.setImage(new Image(new FileInputStream(fileRef1)));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void doBrowse2(ActionEvent event) {

        try {
            FileChooser chooser = new FileChooser();

            chooser.setTitle("Select Image");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
            );

             fileRef2 = chooser.showOpenDialog(btnBrowse2.getScene().getWindow());

            if (fileRef2 != null) {
                    prev2.setImage(new Image(new FileInputStream(fileRef2)));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void doClear(ActionEvent event) {
        txtAddr.clear();
        txtCity.clear();
        txtMail.clear();
        txtMob.clear();
        txtName.clear();
        prev1.setImage(null);
        prev2.setImage(null);
        comboType.getSelectionModel().select(0);


    }

    @FXML
    void doDelete(ActionEvent event) {
        try{
            PreparedStatement pst=con.prepareStatement("delete from Customer where mobile=?");
            pst.setLong(1, Long.parseLong(txtMob.getText()));

            int count =pst.executeUpdate();
            if(count>0)
                System.out.println("Record Deleted Successfully");
            else
                System.out.println("Record not found");
        }
        catch(Exception exp){
            exp.printStackTrace();
        }

    }

    @FXML
    void doSave(ActionEvent event) {
        try {
            PreparedStatement pst = con.prepareStatement("insert into Customer values(?,?,?,?,?,?,?,?,?)");
            pst.setLong(1,Long.parseLong(txtMob.getText()));
            pst.setString(2,txtName.getText());
            pst.setString(3,txtAddr.getText());
            pst.setString(4,txtCity.getText());
            pst.setString(5,txtMail.getText());
            pst.setString(6,comboType.getValue());

            //For customer photo
            File file1=new File(fileRef1.getAbsolutePath());
            FileInputStream stream1= new FileInputStream(file1);

            pst.setBinaryStream(7, (InputStream) stream1 ,(int)(file1.length()));

            //For adhaar photo
            File file2=new File(fileRef2.getAbsolutePath());
            FileInputStream stream2= new FileInputStream(file2);

            pst.setBinaryStream(8, (InputStream) stream2 ,(int)(file2.length()));

            //Now the date
            LocalDate today=LocalDate.now();
            java.sql.Date doe1=java.sql.Date.valueOf(today);
            pst.setDate(9,doe1);

            pst.executeUpdate();
            System.out.println("Record saved Successfully");


        }
        catch(Exception exp){
            exp.printStackTrace();
        }
    }

    @FXML
    void doSearch(ActionEvent event) {
        try{
            PreparedStatement pst =con.prepareStatement("select * from Customer where mobile=?");
            pst.setLong(1,Long.parseLong(txtMob.getText()));
            ResultSet rs=pst.executeQuery();

            if(rs.next()){
                txtName.setText(rs.getString("cname"));
                txtAddr.setText(rs.getString("address"));
                txtCity.setText(rs.getString("city"));
                txtMail.setText(rs.getString("email"));

                comboType.setValue(rs.getString("ctype"));

                prev1.setImage(new Image(rs.getBinaryStream("pic")));
                prev2.setImage(new Image(rs.getBinaryStream("acard")));

                System.out.println("Record Found");
            }
            else{
                System.out.println("Record Not Found");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doUpdate(ActionEvent event) {
        try {
            PreparedStatement pst = con.prepareStatement(
                    "update Customer SET cname=?, address=?, city=?, email=?, ctype=?, pic=?, acard=?, doe=? WHERE mobile=?");

            pst.setString(1, txtName.getText());
            pst.setString(2, txtAddr.getText());
            pst.setString(3, txtCity.getText());
            pst.setString(4, txtMail.getText());
            pst.setString(5, comboType.getValue());

            //For Customer photo
            FileInputStream stream1 = new FileInputStream(fileRef1);
            pst.setBinaryStream(6, stream1, (int) fileRef1.length());

            //For Aadhaar photo
            FileInputStream stream2 = new FileInputStream(fileRef2);
            pst.setBinaryStream(7, stream2, (int) fileRef2.length());

            //For Date
            LocalDate today = LocalDate.now();
            pst.setDate(8, java.sql.Date.valueOf(today));

            // Mobile (WHERE condition)
            pst.setLong(9, Long.parseLong(txtMob.getText()));

            pst.executeUpdate();
            System.out.println("Record Updated Successfully");

        }
        catch(Exception exp) {
            exp.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        doConnect();

        String ctype[]={"Select", "Seller","Buyer", "Both"};
        comboType.getItems().addAll(ctype);
        comboType.getSelectionModel().select(0);

    }
    Connection con;
    public void doConnect(){
        con= DatabaseConnection.doConnection();
        if(con == null){
            System.out.println("Connection error");
        }
        else{
            System.out.println("All is well");
        }
    }
}
