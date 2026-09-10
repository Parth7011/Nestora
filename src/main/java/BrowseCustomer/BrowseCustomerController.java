package BrowseCustomer;

import java.io.ByteArrayInputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

// OpenPDF Imports
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import javafx.beans.Observable;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileOutputStream;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import jdbcc.DatabaseConnection;

public class BrowseCustomerController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableView<CustomerBean> TableCustomers;

    @FXML
    private Button btnExcel;

    @FXML
    private Button btnPDF;

    @FXML
    private Button btnShowData;

    @FXML
    private ComboBox<String> comboCategory;

    @FXML
    void doExportExcel(ActionEvent event) {

            try {

                // File Save Dialog
                FileChooser chooser = new FileChooser();
                chooser.setTitle("Save Excel File");
                chooser.getExtensionFilters().add(
                        new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));

                chooser.setInitialFileName("CustomerReport.xlsx");

                File file = chooser.showSaveDialog(btnExcel.getScene().getWindow());

                if (file == null)
                    return;

                // Create Workbook
                Workbook workbook = new XSSFWorkbook();
                Sheet sheet = workbook.createSheet("Customers");

                // Header Row
                Row header = sheet.createRow(0);

                header.createCell(0).setCellValue("Customer Name");
                header.createCell(1).setCellValue("Mobile");
                header.createCell(2).setCellValue("Address");
                header.createCell(3).setCellValue("City");
                header.createCell(4).setCellValue("Email");
                header.createCell(5).setCellValue("Customer Type");
                header.createCell(6).setCellValue("Date");

                // Write Table Data
                int rowNo = 1;

                for(CustomerBean obj : TableCustomers.getItems()){

                    Row row = sheet.createRow(rowNo++);

                    row.createCell(0).setCellValue(obj.getCname());
                    row.createCell(1).setCellValue(obj.getMobile());
                    row.createCell(2).setCellValue(obj.getAddress());
                    row.createCell(3).setCellValue(obj.getCity());
                    row.createCell(4).setCellValue(obj.getEmail());
                    row.createCell(5).setCellValue(obj.getCtype());
                    row.createCell(6).setCellValue(obj.getDoe());
                }

                // Auto Size Columns
                for(int i=0;i<7;i++){
                    sheet.autoSizeColumn(i);
                }

                // Save File
                FileOutputStream fos = new FileOutputStream(file);

                workbook.write(fos);

                fos.close();
                workbook.close();

                System.out.println("Excel Exported Successfully");

            }
            catch(Exception e){
                e.printStackTrace();
            }

        }

    @FXML
    void doGenPDF(ActionEvent event) {

        try {

            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save PDF File");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));

            chooser.setInitialFileName("CustomerReport.pdf");

            // save dialog
            File file = chooser.showSaveDialog(btnPDF.getScene().getWindow());

            // If user cancels the dialog, stop the function
            if(file == null)
                return;

            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream(file));
            doc.open();
            doc.add(new Paragraph("CUSTOMER REPORT"));

            // Add one blank line after the title
            doc.add(new Paragraph(" "));

            // Create a table with 7 columns
            PdfPTable table = new PdfPTable(7);

            table.addCell("Customer Name");
            table.addCell("Mobile");
            table.addCell("Address");
            table.addCell("City");
            table.addCell("Email");
            table.addCell("Customer Type");
            table.addCell("Date");

            // Loop through every customer displayed in the TableView
            for(CustomerBean obj : TableCustomers.getItems()){

                table.addCell(obj.getCname());
                table.addCell(obj.getMobile());
                table.addCell(obj.getAddress());
                table.addCell(obj.getCity());
                table.addCell(obj.getEmail());
                table.addCell(obj.getCtype());
                table.addCell(obj.getDoe());

            }

            doc.add(table);
            doc.close();
            System.out.println("PDF Generated Successfully.");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    void doShowData(ActionEvent event) {

            TableCustomers.setItems(getAllRecords());

    }

    ObservableList<CustomerBean> getAllRecords(){

        ObservableList<CustomerBean> list = FXCollections.observableArrayList();
        try{
            String category = comboCategory.getValue();

            PreparedStatement pst;

            if(category.equals("Select") || category.equals("All")){

                pst = con.prepareStatement(
                        "SELECT * FROM Customer");

            }
            else{

                pst = con.prepareStatement(
                        "SELECT * FROM Customer WHERE ctype=?");

                pst.setString(1, category);
            }

            ResultSet rs = pst.executeQuery();

            while(rs.next()){
                String mob=rs.getString("mobile");
                String cname=rs.getString("cname");
                String address=rs.getString("address");
                String city=rs.getString("city");
                String email=rs.getString("email");
                String ctype=rs.getString("ctype");

                //getting Customer pic in bytes
                byte[] picBytes=rs.getBytes("pic");
                Image pic=null;

                if(picBytes != null){
                    pic =new Image(new ByteArrayInputStream(picBytes));

                }

                //Aadhaar pic
                byte[] acardBytes=rs.getBytes("acard");

                Image acard = null;
                if(acardBytes != null){
                    acard = new Image(new ByteArrayInputStream(acardBytes));
                }

                //Date
                String doe=rs.getString("doe");

                CustomerBean obj=new CustomerBean(cname, mob ,address, city,email,ctype,doe,pic,acard,picBytes,acardBytes);
                list.add(obj);
            }
        }
        catch(Exception e){
                e.printStackTrace();
        }
        return list;
    }
    public void CreateTable(){
        TableCustomers.getColumns().clear();

        TableColumn<CustomerBean, String> nameCol=new TableColumn<CustomerBean, String>("Customer Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("cname"));//prop Name
        nameCol.setMinWidth(100);

        TableColumn<CustomerBean, String> mobileCol=new TableColumn<CustomerBean, String>("Mobile");
        mobileCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("mobile"));//prop Name
        mobileCol.setMinWidth(100);

        TableColumn<CustomerBean, String> addressCol=new TableColumn<CustomerBean, String>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("address"));//prop Name
        addressCol.setMinWidth(100);

        TableColumn<CustomerBean, String> cityCol=new TableColumn<CustomerBean, String>("City");
        cityCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("city"));//prop Name
        cityCol.setMinWidth(100);

        TableColumn<CustomerBean, String> emailCol=new TableColumn<CustomerBean, String>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("email"));//prop Name
        emailCol.setMinWidth(100);

        TableColumn<CustomerBean, String> ctypeCol=new TableColumn<CustomerBean, String>("Customer Type");
        ctypeCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("ctype"));//prop Name
        ctypeCol.setMinWidth(100);

        TableColumn<CustomerBean, String> dateCol=new TableColumn<CustomerBean, String>("Date Of Entry");
        dateCol.setCellValueFactory(new PropertyValueFactory<CustomerBean, String>("doe"));//prop Name
        dateCol.setMinWidth(100);

        TableColumn<CustomerBean, Image> picCol = new TableColumn<>("Customer Pic");
        picCol.setCellValueFactory(new PropertyValueFactory<>("pic"));
        picCol.setMinWidth(100);

        picCol.setCellFactory(column -> new TableCell<CustomerBean, Image>() {

            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(Image image, boolean empty) {

                super.updateItem(image, empty);

                if (empty || image == null) {
                    setGraphic(null);
                } else {
                    imageView.setImage(image);
                    imageView.setFitWidth(60);
                    imageView.setFitHeight(60);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                }
            }
        });

        TableColumn<CustomerBean, Image> acardCol = new TableColumn<>("Aadhaar Pic");
        acardCol.setCellValueFactory(new PropertyValueFactory<>("acard"));
        acardCol.setMinWidth(100);

        acardCol.setCellFactory(column -> new TableCell<CustomerBean, Image>() {

            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(Image image, boolean empty) {

                super.updateItem(image, empty);

                if (empty || image == null) {
                    setGraphic(null);
                } else {
                    imageView.setImage(image);
                    imageView.setFitWidth(60);
                    imageView.setFitHeight(60);
                    imageView.setPreserveRatio(true);
                    setGraphic(imageView);
                }
            }
        });

        TableCustomers.getColumns().addAll(nameCol,mobileCol,addressCol,cityCol,emailCol,ctypeCol,dateCol,picCol,acardCol);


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

    @FXML
    void initialize() {
       doConnect();
       CreateTable();

       String category[]={"Select","Seller","Buyer","Both", "All"};
       comboCategory.getItems().addAll(category);
       comboCategory.getSelectionModel().select(0);

    }
}
