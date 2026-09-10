package Property;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import jdbcc.DatabaseConnection;

public class PropertyController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnBrowse1;

    @FXML
    private Button btnBrowse2;

    @FXML
    private Button btnFetch;

    @FXML
    private Button btnList;

    @FXML
    private Button btnRemove;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> comboApproved;

    @FXML
    private ComboBox<String> comboProp;

    @FXML
    private ImageView imgPrev1;

    @FXML
    private ImageView imgPrev2;

    @FXML
    private ToggleGroup propertyType;

    @FXML
    private ToggleGroup constructionType;

    @FXML
    private RadioButton rdAgri;

    @FXML
    private RadioButton rdComm;

    @FXML
    private RadioButton rdCons;

    @FXML
    private RadioButton rdPlot;

    @FXML
    private RadioButton rdRes;

    @FXML
    private TextField txtAddr;

    @FXML
    private TextField txtArea;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtDirection;

    @FXML
    private TextField txtFront;

    @FXML
    private TextField txtInfo;

    @FXML
    private TextField txtLeft;

    @FXML
    private TextField txtMob;

    @FXML
    private TextField txtPrice;

    @FXML
    private TextField txtRear;

    @FXML
    private TextField txtRight;

    @FXML
    private TextField txtSq;

    File fileRef1;
    File fileRef2;
    @FXML
    void doBrowse1(ActionEvent event) {
        try {
            FileChooser chooser = new FileChooser();

            chooser.setTitle("Select Image File");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image File", "*.jpeg","*.jpg", "*.png", "*.gif"));

            fileRef1 = chooser.showOpenDialog(btnBrowse1.getScene().getWindow());
            if (fileRef1 != null) {
                imgPrev1.setImage(new Image(new FileInputStream(fileRef1)));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doBrowse2(ActionEvent event) {
        try{
            FileChooser chooser =new FileChooser();
            chooser.setTitle("Select Image File");

            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image File", "*.jpeg","*.jpg", "*.png", "*.gif"));

            fileRef2=chooser.showOpenDialog(btnBrowse2.getScene().getWindow());
            if (fileRef2 != null) {
                imgPrev2.setImage((new Image(new FileInputStream(fileRef2))));
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

    ArrayList<Integer> ridList= new ArrayList<>();
    int selectedRid =-1;

    @FXML
    void doFetch(ActionEvent event) {

        try{
            comboProp.getItems().clear();
            ridList.clear();

            PreparedStatement pst =con.prepareStatement("select rid from properties where mobile=? and status='Active' ");
            pst.setString(1, txtMob.getText());
            ResultSet rs = pst.executeQuery();

            int count = 1;

            while(rs.next())
            {
                ridList.add(rs.getInt("rid"));

                comboProp.getItems().add("Prop" + count);

                count++;
            }

            if(count==1)
                System.out.println("No Property Found");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doList(ActionEvent event) {
        try{
            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO properties(" +
                            "mobile, location, area,city, size, front, rear, leftside, rightside, " +
                            "direction, proptype, constype, approvedby, price, otherinfo, pic1, pic2, status) " +
                            "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pst.setString(1,txtMob.getText());
            pst.setString(2,txtAddr.getText());
            pst.setString(3,txtArea.getText());
            pst.setString(4,txtCity.getText());
            pst.setFloat(5,Float.parseFloat(txtSq.getText()));
            pst.setFloat(6,Float.parseFloat(txtFront.getText()));
            pst.setFloat(7,Float.parseFloat(txtRear.getText()));
            pst.setFloat(8,Float.parseFloat(txtLeft.getText()));
            pst.setFloat(9,Float.parseFloat(txtRight.getText()));
            pst.setString(10,txtDirection.getText());

            //Now saving the radio button within the same toggle group
            // in this we downcast the output of the toggle interface object to radio button as the interface toggle\
            // does not have any getText method so ptype will store the selected radio button
            if(propertyType.getSelectedToggle() == null)
            {
                System.out.println("Select Property Type");
                return;
            }
            if(constructionType.getSelectedToggle() == null)
            {
                System.out.println("Select Construction Type");
                return;
            }

            String ptype= ((RadioButton) propertyType.getSelectedToggle()).getText();
            pst.setString(11,ptype);

            String contype= ((RadioButton) constructionType.getSelectedToggle()).getText();
            pst.setString(12, contype);

            pst.setString(13, comboApproved.getValue());
            pst.setDouble(14, Double.parseDouble(txtPrice.getText()));
            pst.setString(15, txtInfo.getText());

            //images
            if(fileRef1 == null)
            {
                System.out.println("Please Select Property Image");
                return;
            }
            File file1=new File(fileRef1.getAbsolutePath());
            FileInputStream stream1=new FileInputStream(file1);

            pst.setBinaryStream(16, (InputStream) stream1, (int)file1.length());

            //image 2 is optional
            if(fileRef2 != null){
                File file2=new File(fileRef2.getAbsolutePath());
                FileInputStream stream2= new FileInputStream(file2);

                pst.setBinaryStream(17, (InputStream) stream2, (int)file2.length());
            }
            else{
                pst.setNull(17,java.sql.Types.BLOB);
            }

            pst.setString(18,"Active");
            pst.executeUpdate();
            System.out.println("Record Saved Successfully");
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

    @FXML
    void doRemove(ActionEvent event) {
        try {

            PreparedStatement pst = con.prepareStatement("UPDATE properties SET status=? WHERE rid=?");
            pst.setString(1, "Removed");
            pst.setInt(2, selectedRid);

            int count = pst.executeUpdate();

            if(count > 0)
                System.out.println("Property Removed Successfully");
            else
                System.out.println("Property Not Found");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doShowProperty(ActionEvent event) {
        try {

            // Get selected index from ComboBox
            int index = comboProp.getSelectionModel().getSelectedIndex();

            if (index == -1)
                return;

            // Get the RID of selected property
            selectedRid = ridList.get(index);

            // Search that property
            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM properties WHERE rid=? and status='Active'");

            pst.setInt(1, selectedRid);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                // Text Fields
                txtMob.setText(rs.getString("mobile"));
                txtAddr.setText(rs.getString("location"));
                txtArea.setText(rs.getString("area"));
                txtCity.setText(rs.getString("city"));

                txtSq.setText(String.valueOf(rs.getFloat("size")));
                txtFront.setText(String.valueOf(rs.getFloat("front")));
                txtRear.setText(String.valueOf(rs.getFloat("rear")));
                txtLeft.setText(String.valueOf(rs.getFloat("leftside")));
                txtRight.setText(String.valueOf(rs.getFloat("rightside")));

                txtDirection.setText(rs.getString("direction"));

                txtPrice.setText(String.valueOf(rs.getDouble("price")));

                txtInfo.setText(rs.getString("otherinfo"));

                // ComboBox
                comboApproved.setValue(rs.getString("approvedby"));

                // Property Type Radio Buttons
                String ptype = rs.getString("proptype");

                if (ptype.equals("Residential"))
                    rdRes.setSelected(true);
                else if (ptype.equals("Commercial"))
                    rdComm.setSelected(true);
                else
                    rdAgri.setSelected(true);

                // Construction Type Radio Buttons
                String ctype = rs.getString("constype");

                if (ctype.equals("Plot"))
                    rdPlot.setSelected(true);
                else
                    rdCons.setSelected(true);

                // Property Image
                InputStream is1 = rs.getBinaryStream("pic1");

                if (is1 != null)
                    imgPrev1.setImage(new Image(is1));
                else
                    imgPrev1.setImage(null);

                // Optional Image
                InputStream is2 = rs.getBinaryStream("pic2");

                if (is2 != null)
                    imgPrev2.setImage(new Image(is2));
                else
                    imgPrev2.setImage(null);

            } else {

                System.out.println("Property Not Found");

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doUpdate(ActionEvent event) {

        try {

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE properties SET " +
                            "mobile=?, location=?, area=?, city=?, size=?, front=?, rear=?, " +
                            "leftside=?, rightside=?, direction=?, proptype=?, constype=?, " +
                            "approvedby=?, price=?, otherinfo=?, pic1=?, pic2=? " +
                            "WHERE rid=?");

            pst.setString(1, txtMob.getText());
            pst.setString(2, txtAddr.getText());
            pst.setString(3, txtArea.getText());
            pst.setString(4, txtCity.getText());
            pst.setFloat(5, Float.parseFloat(txtSq.getText()));
            pst.setFloat(6, Float.parseFloat(txtFront.getText()));
            pst.setFloat(7, Float.parseFloat(txtRear.getText()));
            pst.setFloat(8, Float.parseFloat(txtLeft.getText()));
            pst.setFloat(9, Float.parseFloat(txtRight.getText()));
            pst.setString(10, txtDirection.getText());

            // Property Type
            String ptype = ((RadioButton) propertyType.getSelectedToggle()).getText();
            pst.setString(11, ptype);

            // Construction Type
            String contype = ((RadioButton) constructionType.getSelectedToggle()).getText();
            pst.setString(12, contype);

            pst.setString(13, comboApproved.getValue());
            pst.setDouble(14, Double.parseDouble(txtPrice.getText()));
            pst.setString(15, txtInfo.getText());

            // First Image (Required)
            FileInputStream stream1 = new FileInputStream(fileRef1);
            pst.setBinaryStream(16, stream1, (int) fileRef1.length());

            // Second Image (Optional)
            if (fileRef2 != null) {

                FileInputStream stream2 = new FileInputStream(fileRef2);
                pst.setBinaryStream(17, stream2, (int) fileRef2.length());
                stream2.close();

            } else {

                pst.setNull(17, java.sql.Types.BLOB);

            }

            // Selected Property RID
            pst.setInt(18, selectedRid);

            int count = pst.executeUpdate();
            stream1.close();

            if (count > 0)
                System.out.println("Property Updated Successfully");
            else
                System.out.println("Property Not Found");

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        doConnect();

        String authorities[] = {
                "Select",
                "GMADA",
                "PUDA",
                "DTCP",
                "Municipal Corporation",
                "Municipal Council",
                "Gram Panchayat",
                "Improvement Trust",
                "HSVP (HUDA)",
                "Other",
                "Not Applicable"
        };

        comboApproved.getItems().addAll(authorities);
        comboApproved.getSelectionModel().select(0);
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
