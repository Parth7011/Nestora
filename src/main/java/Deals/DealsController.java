package Deals;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import jdbcc.DatabaseConnection;

public class DealsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ToggleGroup Deal;

    @FXML
    private Button btnFetch;

    @FXML
    private Button btnModify;

    @FXML
    private Button btnSave;

    @FXML
    private DatePicker dateDeal;

    @FXML
    private DatePicker dateReg;

    @FXML
    private RadioButton radCancelled;

    @FXML
    private RadioButton radCompleted;

    @FXML
    private RadioButton radOngoing;

    @FXML
    private TextField txtAdvReceive;

    @FXML
    private TextField txtBalance;

    @FXML
    private TextField txtBuyer;

    @FXML
    private TextField txtBuyerMob;

    @FXML
    private TextField txtDownPay;

    @FXML
    private TextField txtFinalDeal;

    @FXML
    private TextField txtPropertyId;

    @FXML
    private TextField txtSeller;

    @FXML
    private TextField txtSellerMob;

    @FXML
    private TextField txtTotalComm;

    @FXML
    void doFetch(ActionEvent event) {

        try {

            PreparedStatement pst = con.prepareStatement(

                    "SELECT p.mobile, c.cname, d.* " +
                            "FROM properties p " +
                            "INNER JOIN Customer c " +
                            "ON p.mobile=c.mobile " +
                            "LEFT JOIN Deals d " +
                            "ON p.rid=d.rid " +
                            "WHERE p.rid=?");

            pst.setInt(1,
                    Integer.parseInt(txtPropertyId.getText()));

            ResultSet rs = pst.executeQuery();

            if(rs.next())
            {

                // Seller Details
                txtSeller.setText(rs.getString("cname"));
                txtSellerMob.setText(rs.getString("mobile"));

                // Buyer Details
                txtBuyer.setText(rs.getString("buyer"));
                txtBuyerMob.setText(rs.getString("buyerContact"));

                // Amount Details
                txtFinalDeal.setText(rs.getString("finalAmt"));
                txtDownPay.setText(rs.getString("downPmt"));
                txtTotalComm.setText(rs.getString("totalcom"));
                txtAdvReceive.setText(rs.getString("adv"));
                txtBalance.setText(rs.getString("bal"));

                // Dates
                java.sql.Date dealDate = rs.getDate("dtOfDeal");

                if(dealDate != null)
                    dateDeal.setValue(dealDate.toLocalDate());

                java.sql.Date regDate = rs.getDate("dtOfReg");

                if(regDate != null)
                    dateReg.setValue(regDate.toLocalDate());

                // Status
                String status = rs.getString("status");

                if(status != null)
                {
                    if(status.equals("Ongoing"))
                        radOngoing.setSelected(true);

                    else if(status.equals("Completed"))
                        radCompleted.setSelected(true);

                    else if(status.equals("Cancelled"))
                        radCancelled.setSelected(true);
                }

            }
            else
            {
                System.out.println("Property Not Found");
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }

    @FXML
    void doModify(ActionEvent event) {
        try {

            PreparedStatement pst = con.prepareStatement(

                    "UPDATE Deals SET " +
                            "seller=?, sellerContact=?, buyer=?, buyerContact=?, " +
                            "finalAmt=?, downPmt=?, totalcom=?, adv=?, bal=?, " +
                            "dtOfDeal=?, dtOfReg=?, status=? " +
                            "WHERE rid=?");

            // Seller Details
            pst.setString(1, txtSeller.getText());
            pst.setString(2, txtSellerMob.getText());

            // Buyer Details
            pst.setString(3, txtBuyer.getText());
            pst.setString(4, txtBuyerMob.getText());

            // Amount Details
            pst.setDouble(5, Double.parseDouble(txtFinalDeal.getText()));
            pst.setDouble(6, Double.parseDouble(txtDownPay.getText()));
            pst.setDouble(7, Double.parseDouble(txtTotalComm.getText()));
            pst.setDouble(8, Double.parseDouble(txtAdvReceive.getText()));
            pst.setDouble(9, Double.parseDouble(txtBalance.getText()));

            // Deal Date
            LocalDate dealDate = dateDeal.getValue();
            java.sql.Date sqlDealDate = java.sql.Date.valueOf(dealDate);
            pst.setDate(10, sqlDealDate);

            // Registration Date
            LocalDate regDate = dateReg.getValue();
            java.sql.Date sqlRegDate = java.sql.Date.valueOf(regDate);
            pst.setDate(11, sqlRegDate);

            // Deal Status
            String status = ((RadioButton) Deal.getSelectedToggle()).getText();
            pst.setString(12, status);

            // Property ID (WHERE condition)
            pst.setInt(13, Integer.parseInt(txtPropertyId.getText()));

            int count = pst.executeUpdate();

            if(count > 0)
                System.out.println("Deal Updated Successfully");
            else
                System.out.println("No Deal Found for this Property");

        }
        catch(Exception e){
            e.printStackTrace();
        }

    }



    @FXML
    void doSave(ActionEvent event) {

        try {
            // Check if a deal already exists
            PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM Deals WHERE rid=?");

            check.setInt(1, Integer.parseInt(txtPropertyId.getText()));

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                System.out.println("Deal already exists for this Property.");
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO Deals(" +
                            "rid,seller,sellerContact,buyer,buyerContact," +
                            "finalAmt,downPmt,totalcom,adv,bal," +
                            "dtOfDeal,dtOfReg,status)" +
                            " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)");

            pst.setInt(1, Integer.parseInt(txtPropertyId.getText()));
            pst.setString(2, txtSeller.getText());
            pst.setString(3, txtSellerMob.getText());
            pst.setString(4, txtBuyer.getText());
            pst.setString(5, txtBuyerMob.getText());

            pst.setDouble(6, Double.parseDouble(txtFinalDeal.getText()));
            pst.setDouble(7, Double.parseDouble(txtDownPay.getText()));
            pst.setDouble(8, Double.parseDouble(txtTotalComm.getText()));
            pst.setDouble(9, Double.parseDouble(txtAdvReceive.getText()));
            pst.setDouble(10, Double.parseDouble(txtBalance.getText()));

            // Deal date conversion
            LocalDate dealDate = dateDeal.getValue();
            java.sql.Date sqlDeaLDate = java.sql.Date.valueOf(dealDate);
            pst.setDate(11, sqlDeaLDate);

            //Registration date Conv.
            LocalDate regDate = dateReg.getValue();
            java.sql.Date sqlRegDate = java.sql.Date.valueOf(regDate);
            pst.setDate(12, sqlRegDate);

            String status = ((RadioButton) Deal.getSelectedToggle()).getText();
            pst.setString(13, status);

            pst.executeUpdate();
            System.out.println("Deal Saved Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        doConnect();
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
