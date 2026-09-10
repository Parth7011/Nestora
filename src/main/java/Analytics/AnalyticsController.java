package Analytics;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import jdbcc.DatabaseConnection;

public class AnalyticsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private PieChart chartDealStatus;

    @FXML
    private BarChart<String, Number> chartDealsCity;

    @FXML
    private PieChart chartPropertyStatus;

    @FXML
    private PieChart chartPropertyType;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    Connection con;

    //  DATABASE CONNECTION

    public void doConnect() {

        con = DatabaseConnection.doConnection();

        if (con == null) {
            System.out.println("Connection Error");
        } else {
            System.out.println("Connected Successfully");
        }
    }

    //  PROPERTY STATUS PIE CHART

    public void propertyStatusChart() {

        String query = "SELECT status, COUNT(*) AS count FROM properties GROUP BY status";

        try (
                PreparedStatement pst = con.prepareStatement(query);
                ResultSet rs = pst.executeQuery()) {

            ObservableList<PieChart.Data> data = FXCollections.observableArrayList();

            while (rs.next()) {
                data.add(new PieChart.Data(
                        rs.getString("status"),
                        rs.getInt("count")));
            }

            chartPropertyStatus.setData(data);
            chartPropertyStatus.setTitle("Property Status");
            chartPropertyStatus.setAnimated(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  PROPERTY TYPE PIE CHART

    public void propertyTypeChart() {

        String query = "SELECT proptype, COUNT(*) AS count FROM properties GROUP BY proptype";

        try (
                PreparedStatement pst = con.prepareStatement(query);
                ResultSet rs = pst.executeQuery()) {

            ObservableList<PieChart.Data> data = FXCollections.observableArrayList();

            while (rs.next()) {
                data.add(new PieChart.Data(
                        rs.getString("proptype"),
                        rs.getInt("count")));
            }

            chartPropertyType.setData(data);
            chartPropertyType.setTitle("Property Types");
            chartPropertyType.setAnimated(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  DEAL STATUS PIE CHART

    public void dealStatusChart() {

        String query = "SELECT status, COUNT(*) AS count FROM Deals GROUP BY status";

        try (
                PreparedStatement pst = con.prepareStatement(query);
                ResultSet rs = pst.executeQuery()) {

            ObservableList<PieChart.Data> data = FXCollections.observableArrayList();

            while (rs.next()) {
                data.add(new PieChart.Data(
                        rs.getString("status"),
                        rs.getInt("count")));
            }

            chartDealStatus.setData(data);
            chartDealStatus.setTitle("Deal Status");
            chartDealStatus.setAnimated(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  DEALS BY CITY BAR CHART

    public void dealsByCityChart() {

        String query = """
                SELECT p.city, COUNT(*) AS count
                FROM Deals d
                JOIN properties p ON d.rid = p.rid
                GROUP BY p.city
                """;

        try (
                PreparedStatement pst = con.prepareStatement(query);
                ResultSet rs = pst.executeQuery()) {

            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Deals per City");

            while (rs.next()) {

                series.getData().add(
                        new XYChart.Data<>(
                                rs.getString("city"),
                                rs.getInt("count")));
            }

            chartDealsCity.getData().clear();
            chartDealsCity.getData().add(series);
            chartDealsCity.setTitle("Deals by City");
            chartDealsCity.setAnimated(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {

        doConnect();

        if (con != null) {

            // Axis Labels
            xAxis.setLabel("City");
            yAxis.setLabel("Number of Deals");

            // Load Charts
            propertyStatusChart();
            propertyTypeChart();
            dealStatusChart();
            dealsByCityChart();

        } else {
            System.out.println("Unable to load analytics. Database connection failed.");
        }
    }
}