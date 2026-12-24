module com.example.pms {
    requires javafx.controls;
    requires javafx.fxml;

    //SQL
    requires java.sql;

    //Excel
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;

    //PDF
    requires com.github.librepdf.openpdf;
    requires jakarta.mail;

    //env
    requires io.github.cdimascio.dotenv.java;
    requires mysql.connector.j;

    opens com.example.pms to javafx.fxml;
    exports com.example.pms;

    opens Customer to javafx.fxml;
    exports Customer;

    opens jdbcc to javafx.fxml;
    exports jdbcc;

    opens Property to javafx.fxml;
    exports Property;

    opens Deals to javafx.fxml;
    exports Deals;

    opens Login to javafx.fxml;
    exports Login;

    opens DashBoard to javafx.fxml;
    exports DashBoard;

    opens BrowseCustomer to javafx.fxml;
    exports BrowseCustomer;

    opens BrowseProperties to javafx.fxml;
    exports BrowseProperties;

    opens BrowseDeals to javafx.fxml;
    exports BrowseDeals;

    opens Analytics to javafx.fxml;
    exports Analytics;


}