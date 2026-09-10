package BrowseDeals;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import jdbcc.DatabaseConnection;

import javafx.stage.FileChooser;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

// OpenPDF Imports
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;

public class BrowseDealsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ToggleGroup RegStatus;

    @FXML
    private TableView<DealsBean> TableDeals;

    @FXML
    private Button btnDetails;

    @FXML
    private Button btnExcel;

    @FXML
    private Button btnPDF;

    @FXML
    private DatePicker dateReg;

    @FXML
    private RadioButton radDoneReg;

    @FXML
    private RadioButton radPenReg;

    @FXML
    private TextField txtSearch;

    @FXML
    void doExportExcel(ActionEvent event) {

        try {

            // Ask the user where to save the Excel file
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save Excel File");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));
            chooser.setInitialFileName("DealsReport.xlsx");

            File file = chooser.showSaveDialog(btnExcel.getScene().getWindow());

            if(file == null)
                return;

            // Create workbook and sheet
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Deals");

            // Create heading row
            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Property ID");
            header.createCell(1).setCellValue("Seller");
            header.createCell(2).setCellValue("Seller Mobile");
            header.createCell(3).setCellValue("Buyer");
            header.createCell(4).setCellValue("Buyer Mobile");
            header.createCell(5).setCellValue("Final Amount");
            header.createCell(6).setCellValue("Down Payment");
            header.createCell(7).setCellValue("Commission");
            header.createCell(8).setCellValue("Advance");
            header.createCell(9).setCellValue("Balance");
            header.createCell(10).setCellValue("Deal Date");
            header.createCell(11).setCellValue("Registration Date");
            header.createCell(12).setCellValue("Status");

            // Fill rows
            int rowNo = 1;

            for(DealsBean obj : TableDeals.getItems()){

                Row row = sheet.createRow(rowNo++);

                row.createCell(0).setCellValue(obj.getRid());
                row.createCell(1).setCellValue(obj.getSeller());
                row.createCell(2).setCellValue(obj.getSellerContact());
                row.createCell(3).setCellValue(obj.getBuyer());
                row.createCell(4).setCellValue(obj.getBuyerContact());
                row.createCell(5).setCellValue(obj.getFinalAmt());
                row.createCell(6).setCellValue(obj.getDownPmt());
                row.createCell(7).setCellValue(obj.getTotalCom());
                row.createCell(8).setCellValue(obj.getAdv());
                row.createCell(9).setCellValue(obj.getBal());
                row.createCell(10).setCellValue(obj.getDtOfDeal());
                row.createCell(11).setCellValue(obj.getDtOfReg());
                row.createCell(12).setCellValue(obj.getStatus());

            }

            // Adjust column widths
            for(int i=0;i<13;i++){
                sheet.autoSizeColumn(i);
            }

            FileOutputStream fos = new FileOutputStream(file);

            workbook.write(fos);

            fos.close();
            workbook.close();

            System.out.println("Excel Exported Successfully.");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void doGenPDF(ActionEvent event) {

        try {

            // Ask user where to save PDF
            FileChooser chooser = new FileChooser();

            chooser.setTitle("Save PDF File");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));

            chooser.setInitialFileName("DealsReport.pdf");

            File file = chooser.showSaveDialog(btnPDF.getScene().getWindow());

            if(file == null)
                return;

            // Create PDF document
            Document doc = new Document();

            PdfWriter.getInstance(doc, new FileOutputStream(file));

            doc.open();

            // Heading
            doc.add(new Paragraph("DEALS REPORT"));

            doc.add(new Paragraph(" "));

            // Create table with 13 columns
            PdfPTable table = new PdfPTable(13);

            table.addCell("Property ID");
            table.addCell("Seller");
            table.addCell("Seller Mobile");
            table.addCell("Buyer");
            table.addCell("Buyer Mobile");
            table.addCell("Final Amount");
            table.addCell("Down Payment");
            table.addCell("Commission");
            table.addCell("Advance");
            table.addCell("Balance");
            table.addCell("Deal Date");
            table.addCell("Registration Date");
            table.addCell("Status");

            // Add data
            for(DealsBean obj : TableDeals.getItems()){

                table.addCell(String.valueOf(obj.getRid()));
                table.addCell(obj.getSeller());
                table.addCell(obj.getSellerContact());
                table.addCell(obj.getBuyer());
                table.addCell(obj.getBuyerContact());
                table.addCell(String.valueOf(obj.getFinalAmt()));
                table.addCell(String.valueOf(obj.getDownPmt()));
                table.addCell(String.valueOf(obj.getTotalCom()));
                table.addCell(String.valueOf(obj.getAdv()));
                table.addCell(String.valueOf(obj.getBal()));
                table.addCell(obj.getDtOfDeal());
                table.addCell(obj.getDtOfReg());
                table.addCell(obj.getStatus());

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
    void doShowDetails(ActionEvent event) {
        TableDeals.setItems(getAllRecords());

    }
    ObservableList<DealsBean> getAllRecords(){

        ObservableList<DealsBean> list = FXCollections.observableArrayList();

        try{

            String search = txtSearch.getText().trim();

            PreparedStatement pst;

            // Search by Property ID / Seller Name / Buyer Name / Seller Mobile / Buyer Mobile
            if(!search.isEmpty()){

                pst = con.prepareStatement(
                        "SELECT * FROM Deals " +
                                "WHERE rid=? OR seller LIKE ? OR buyer LIKE ? " +
                                "OR sellerContact=? OR buyerContact=?");

                pst.setInt(1, Integer.parseInt(search));
                pst.setString(2, "%" + search + "%");
                pst.setString(3, "%" + search + "%");
                pst.setString(4, search);
                pst.setString(5, search);

            }
           // Filter by Registration Date
            else if(dateReg.getValue() != null){

                pst = con.prepareStatement(
                        "SELECT * FROM Deals WHERE dtOfReg >= ?");

                pst.setDate(1, java.sql.Date.valueOf(dateReg.getValue()));

            }
            // Registration Completed
            else if(radDoneReg.isSelected()){

                pst = con.prepareStatement(
                        "SELECT * FROM Deals WHERE status='Completed'");

            }
            // Registration Pending
            else if(radPenReg.isSelected()){

                pst = con.prepareStatement(
                        "SELECT * FROM Deals WHERE status='Ongoing'");

            }
            // Show All
            else{

                pst = con.prepareStatement(
                        "SELECT * FROM Deals");

            }

            ResultSet rs = pst.executeQuery();

            while(rs.next()){

                int rid = rs.getInt("rid");

                String seller = rs.getString("seller");
                String sellerContact = rs.getString("sellerContact");

                String buyer = rs.getString("buyer");
                String buyerContact = rs.getString("buyerContact");

                double finalAmt = rs.getDouble("finalAmt");
                double downPmt = rs.getDouble("downPmt");
                double totalCom = rs.getDouble("totalcom");
                double adv = rs.getDouble("adv");
                double bal = rs.getDouble("bal");

                String dtOfDeal = rs.getString("dtOfDeal");
                String dtOfReg = rs.getString("dtOfReg");

                String status = rs.getString("status");

                DealsBean obj = new DealsBean(
                        rid,
                        seller,
                        sellerContact,
                        buyer,
                        buyerContact,
                        finalAmt,
                        downPmt,
                        totalCom,
                        adv,
                        bal,
                        dtOfDeal,
                        dtOfReg,
                        status
                );

                list.add(obj);
            }

        }
        catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public void CreateTable(){

        TableDeals.getColumns().clear();

        TableColumn<DealsBean, Integer> ridCol = new TableColumn<>("Property ID");
        ridCol.setCellValueFactory(new PropertyValueFactory<>("rid"));
        ridCol.setMinWidth(80);

        TableColumn<DealsBean, String> sellerCol = new TableColumn<>("Seller");
        sellerCol.setCellValueFactory(new PropertyValueFactory<>("seller"));
        sellerCol.setMinWidth(120);

        TableColumn<DealsBean, String> sellerMobCol = new TableColumn<>("Seller Mobile");
        sellerMobCol.setCellValueFactory(new PropertyValueFactory<>("sellerContact"));
        sellerMobCol.setMinWidth(120);

        TableColumn<DealsBean, String> buyerCol = new TableColumn<>("Buyer");
        buyerCol.setCellValueFactory(new PropertyValueFactory<>("buyer"));
        buyerCol.setMinWidth(120);

        TableColumn<DealsBean, String> buyerMobCol = new TableColumn<>("Buyer Mobile");
        buyerMobCol.setCellValueFactory(new PropertyValueFactory<>("buyerContact"));
        buyerMobCol.setMinWidth(120);

        TableColumn<DealsBean, Double> finalAmtCol = new TableColumn<>("Final Amount");
        finalAmtCol.setCellValueFactory(new PropertyValueFactory<>("finalAmt"));
        finalAmtCol.setMinWidth(120);

        TableColumn<DealsBean, Double> downPayCol = new TableColumn<>("Down Payment");
        downPayCol.setCellValueFactory(new PropertyValueFactory<>("downPmt"));
        downPayCol.setMinWidth(120);

        TableColumn<DealsBean, Double> commCol = new TableColumn<>("Commission");
        commCol.setCellValueFactory(new PropertyValueFactory<>("totalCom"));
        commCol.setMinWidth(100);

        TableColumn<DealsBean, Double> advCol = new TableColumn<>("Advance");
        advCol.setCellValueFactory(new PropertyValueFactory<>("adv"));
        advCol.setMinWidth(100);

        TableColumn<DealsBean, Double> balCol = new TableColumn<>("Balance");
        balCol.setCellValueFactory(new PropertyValueFactory<>("bal"));
        balCol.setMinWidth(100);

        TableColumn<DealsBean, String> dealDateCol = new TableColumn<>("Deal Date");
        dealDateCol.setCellValueFactory(new PropertyValueFactory<>("dtOfDeal"));
        dealDateCol.setMinWidth(120);

        TableColumn<DealsBean, String> regDateCol = new TableColumn<>("Registration Date");
        regDateCol.setCellValueFactory(new PropertyValueFactory<>("dtOfReg"));
        regDateCol.setMinWidth(130);

        TableColumn<DealsBean, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setMinWidth(100);

        TableDeals.getColumns().addAll(
                ridCol,
                sellerCol,
                sellerMobCol,
                buyerCol,
                buyerMobCol,
                finalAmtCol,
                downPayCol,
                commCol,
                advCol,
                balCol,
                dealDateCol,
                regDateCol,
                statusCol
        );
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
        //System.out.println(TableDeals);

        doConnect();
        CreateTable();

    }

}
