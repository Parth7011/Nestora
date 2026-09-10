package BrowseProperties;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import jdbcc.DatabaseConnection;

import java.io.ByteArrayInputStream;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileOutputStream;

public class BrowsePropertiesController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableView<PropertiesBean> TableProperty;

    @FXML
    private Button btnFind;

    @FXML
    private Button btnPDF;

    @FXML
    private ComboBox<String> comboArea;

    @FXML
    private ComboBox<String> comboCity;

    @FXML
    private ComboBox<String> comboConsType;

    @FXML
    private ComboBox<String> comboPropType;

    @FXML
    private TextField txtMInRange;

    @FXML
    private TextField txtMaxRange;

    @FXML
    void doFind(ActionEvent event) {

        TableProperty.setItems(getAllRecords());

    }
    @FXML
    void doGenPDF(ActionEvent event) {

        try {

            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save PDF");
            chooser.setInitialFileName("PropertiesReport.pdf");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));

            File file = chooser.showSaveDialog(null);

            if (file == null)
                return;

            Document document = new Document();

            PdfWriter.getInstance(document,
                    new FileOutputStream(file));

            document.open();

            Font heading = new Font(Font.HELVETICA, 18, Font.BOLD);

            Paragraph title = new Paragraph("Properties Report", heading);
            title.setSpacingAfter(20);

            document.add(title);

            PdfPTable table = new PdfPTable(12);
            table.setWidthPercentage(100);

            // Heading Row
            table.addCell("Property ID");
            table.addCell("Owner Mobile");
            table.addCell("Location");
            table.addCell("Size");
            table.addCell("Front");
            table.addCell("Rear");
            table.addCell("Left Side");
            table.addCell("Right Side");
            table.addCell("Direction");
            table.addCell("Approved By");
            table.addCell("Price");
            table.addCell("Status");

            // Data
            for (PropertiesBean p : TableProperty.getItems()) {

                table.addCell(String.valueOf(p.getRid()));
                table.addCell(p.getMobile());
                table.addCell(p.getLocation());
                table.addCell(String.valueOf(p.getSize()));
                table.addCell(String.valueOf(p.getFront()));
                table.addCell(String.valueOf(p.getRear()));
                table.addCell(String.valueOf(p.getLeftside()));
                table.addCell(String.valueOf(p.getRightside()));
                table.addCell(p.getDirection());
                table.addCell(p.getApprovedby());
                table.addCell(String.valueOf(p.getPrice()));
                table.addCell(p.getStatus());

            }

            document.add(table);

            document.close();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText("PDF Generated Successfully.");
            alert.showAndWait();

        }
        catch (Exception e) {

            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Error Generating PDF.");
            alert.showAndWait();
        }
    }

    public void CreateTable() {

        TableProperty.getColumns().clear();

        // Property ID
        TableColumn<PropertiesBean, Integer> ridCol = new TableColumn<>("Property ID");
        ridCol.setCellValueFactory(new PropertyValueFactory<>("rid"));
        ridCol.setMinWidth(90);

        // Owner Mobile
        TableColumn<PropertiesBean, String> mobileCol = new TableColumn<>("Owner Mobile");
        mobileCol.setCellValueFactory(new PropertyValueFactory<>("mobile"));
        mobileCol.setMinWidth(130);

        // Location
        TableColumn<PropertiesBean, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        locationCol.setMinWidth(150);

        // Size
        TableColumn<PropertiesBean, Double> sizeCol = new TableColumn<>("Size");
        sizeCol.setCellValueFactory(new PropertyValueFactory<>("size"));
        sizeCol.setMinWidth(90);

        // Front
        TableColumn<PropertiesBean, Double> frontCol = new TableColumn<>("Front");
        frontCol.setCellValueFactory(new PropertyValueFactory<>("front"));
        frontCol.setMinWidth(80);

        // Rear
        TableColumn<PropertiesBean, Double> rearCol = new TableColumn<>("Rear");
        rearCol.setCellValueFactory(new PropertyValueFactory<>("rear"));
        rearCol.setMinWidth(80);

        // Left Side
        TableColumn<PropertiesBean, Double> leftCol = new TableColumn<>("Left Side");
        leftCol.setCellValueFactory(new PropertyValueFactory<>("leftside"));
        leftCol.setMinWidth(90);

        // Right Side
        TableColumn<PropertiesBean, Double> rightCol = new TableColumn<>("Right Side");
        rightCol.setCellValueFactory(new PropertyValueFactory<>("rightside"));
        rightCol.setMinWidth(90);

        // Direction
        TableColumn<PropertiesBean, String> directionCol = new TableColumn<>("Direction");
        directionCol.setCellValueFactory(new PropertyValueFactory<>("direction"));
        directionCol.setMinWidth(100);

        // Approved By
        TableColumn<PropertiesBean, String> approvedCol = new TableColumn<>("Approved By");
        approvedCol.setCellValueFactory(new PropertyValueFactory<>("approvedby"));
        approvedCol.setMinWidth(120);

        // Price
        TableColumn<PropertiesBean, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setMinWidth(120);

        // Status
        TableColumn<PropertiesBean, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setMinWidth(100);

        // Property Photo
        TableColumn<PropertiesBean, Image> picCol = new TableColumn<>("Photo");
        picCol.setCellValueFactory(new PropertyValueFactory<>("pic1"));
        picCol.setMinWidth(120);

        picCol.setCellFactory(column -> new TableCell<PropertiesBean, Image>() {

            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(Image image, boolean empty) {

                super.updateItem(image, empty);

                if (empty || image == null) {
                    setGraphic(null);
                } else {
                    imageView.setImage(image);
                    imageView.setFitWidth(80);
                    imageView.setFitHeight(60);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                }
            }
        });

        TableProperty.getColumns().addAll(
                ridCol,
                mobileCol,
                locationCol,
                sizeCol,
                frontCol,
                rearCol,
                leftCol,
                rightCol,
                directionCol,
                approvedCol,
                priceCol,
                statusCol,
                picCol
        );
    }

    ObservableList<PropertiesBean> getAllRecords(){

        ObservableList<PropertiesBean> list = FXCollections.observableArrayList();

        try{

            String city = comboCity.getValue();
            String area = comboArea.getValue();
            String propType = comboPropType.getValue();
            String consType = comboConsType.getValue();

            String min = txtMInRange.getText().trim();
            String max = txtMaxRange.getText().trim();

            String sql = "SELECT * FROM properties WHERE status='Active'";

            // City
            if(city != null && !city.equals("All"))
                sql += " AND city=?";

            // Area
            if(area != null && !area.equals("All"))
                sql += " AND area=?";

            // Property Type
            if(propType != null && !propType.equals("All"))
                sql += " AND proptype=?";

            // Construction Type
            if(consType != null && !consType.equals("All"))
                sql += " AND constype=?";

            // Minimum Price
            if(!min.isEmpty())
                sql += " AND price>=?";

            // Maximum Price
            if(!max.isEmpty())
                sql += " AND price<=?";

            PreparedStatement pst = con.prepareStatement(sql);

            int index = 1;

            if(!city.equals("All"))
                pst.setString(index++, city);

            if(!area.equals("All"))
                pst.setString(index++, area);

            if(!propType.equals("All"))
                pst.setString(index++, propType);

            if(!consType.equals("All"))
                pst.setString(index++, consType);

            if(!min.isEmpty())
                pst.setDouble(index++, Double.parseDouble(min));

            if(!max.isEmpty())
                pst.setDouble(index++, Double.parseDouble(max));

            ResultSet rs = pst.executeQuery();

            while(rs.next()){

                int rid = rs.getInt("rid");
                String mobile = rs.getString("mobile");
                String location = rs.getString("location");

                double size = rs.getDouble("size");
                double front = rs.getDouble("front");
                double rear = rs.getDouble("rear");
                double left = rs.getDouble("leftside");
                double right = rs.getDouble("rightside");

                String direction = rs.getString("direction");
                String approved = rs.getString("approvedby");

                double price = rs.getDouble("price");
                String status = rs.getString("status");

                // Image
                byte[] picBytes = rs.getBytes("pic1");

                Image pic = null;

                if(picBytes != null)
                    pic = new Image(new ByteArrayInputStream(picBytes));

                PropertiesBean obj = new PropertiesBean(
                        rid,
                        mobile,
                        location,
                        size,
                        front,
                        rear,
                        left,
                        right,
                        direction,
                        approved,
                        price,
                        status,
                        pic,
                        picBytes
                );

                list.add(obj);
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public void fillComboBoxes() {

        try {

            PreparedStatement pst;
            ResultSet rs;

            // ---------- City ----------
            pst = con.prepareStatement(
                    "SELECT DISTINCT city FROM properties WHERE status='Active' ORDER BY city");

            rs = pst.executeQuery();

            comboCity.getItems().clear();
            comboCity.getItems().add("All");

            while (rs.next()) {

                String city = rs.getString("city");

                if (city != null)
                    comboCity.getItems().add(city);
            }

            rs.close();
            pst.close();

            comboCity.getSelectionModel().selectFirst();


            // ---------- Area ----------
            pst = con.prepareStatement(
                    "SELECT DISTINCT area FROM properties WHERE status='Active' ORDER BY area");

            rs = pst.executeQuery();

            comboArea.getItems().clear();
            comboArea.getItems().add("All");

            while (rs.next()) {

                String area = rs.getString("area");

                if (area != null)
                    comboArea.getItems().add(area);
            }

            rs.close();
            pst.close();

            comboArea.getSelectionModel().selectFirst();


            // ---------- Property Type ----------
            pst = con.prepareStatement(
                    "SELECT DISTINCT proptype FROM properties WHERE status='Active' ORDER BY proptype");

            rs = pst.executeQuery();

            comboPropType.getItems().clear();
            comboPropType.getItems().add("All");

            while (rs.next()) {

                String type = rs.getString("proptype");

                if (type != null)
                    comboPropType.getItems().add(type);
            }

            rs.close();
            pst.close();

            comboPropType.getSelectionModel().selectFirst();


            // ---------- Construction Type ----------
            pst = con.prepareStatement(
                    "SELECT DISTINCT constype FROM properties WHERE status='Active' ORDER BY constype");

            rs = pst.executeQuery();

            comboConsType.getItems().clear();
            comboConsType.getItems().add("All");

            while (rs.next()) {

                String consType = rs.getString("constype");

                if (consType != null)
                    comboConsType.getItems().add(consType);
            }

            rs.close();
            pst.close();

            comboConsType.getSelectionModel().selectFirst();

        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    Connection con;
    public void doConnect() {
        con = DatabaseConnection.doConnection();
        if (con == null) {
            System.out.println("Connection error");
        } else {
            System.out.println("All is well");
        }
    }

    @FXML
    void initialize() {
        doConnect();
        fillComboBoxes();
        CreateTable();

    }

}
