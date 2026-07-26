package Controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

import Util.Database_Connection;
import Util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class AnalysisController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private BarChart<String,Number> barPropertyType;

    @FXML
    private Button btnBack;

    @FXML
    private Label lblAvailable;

    @FXML
    private Label lblAvailableProperties;

    @FXML
    private Label lblBuyerCount;

    @FXML
    private Label lblCompletedDeals;

    @FXML
    private Label lblCustomers;

    @FXML
    private Label lblDeals;

    @FXML
    private Label lblProperties;

    @FXML
    private Label lblRevenue;

    @FXML
    private Label lblSellerCount;

    @FXML
    private Label lblSold;

    @FXML
    private Label lblSoldProperties;

    @FXML
    private Label lblUnderDeal;

    @FXML
    private PieChart pieCustomer;

    @FXML
    private BarChart<String, Number> barDealStatus;

    @FXML
    private PieChart piePropertyStatus;

    @FXML
    void doBack(ActionEvent event) {
        SceneSwitcher.switchScene("/view/Dashboard.fxml","EstateFlow - Dashboard",event);
    }

    @FXML
    void initialize() {
        doConnect();
        loadSummaryCards();
        loadPropertyStatusChart();
        loadCustomerAnalysisChart();
        loadDealAnalysisChart();
        loadPropertyTypeChart();
    }

    void loadSummaryCards(){
        lblCustomers.setText(String.valueOf(getCount("Select count(*) from customer")));
        lblProperties.setText(String.valueOf(getCount("Select count(*) from property")));
        lblDeals.setText(String.valueOf(getCount("Select count(*) from deals where status='Ongoing' ")));

        int sold=getCount("Select count(*) from property where status='sold'");
        lblSold.setText(String.valueOf(sold));
        lblSoldProperties.setText(String.valueOf(sold));

        int available=getCount("Select count(*) from property where status='Available'");
        lblAvailable.setText(String.valueOf(available));
        lblAvailableProperties.setText(String.valueOf(available));

        lblUnderDeal.setText(String.valueOf(getCount("Select count(*) from property where status='Under Deal' ")));

        lblBuyerCount.setText(String.valueOf(getCount("select count(distinct buyer_mobile) from deals")));
        lblSellerCount.setText(String.valueOf(getCount("select count(distinct seller_mobile) from deals")));

        lblCompletedDeals.setText(String.valueOf(getCount("Select count(*) from deals where status='Completed'")));

        long revenue=getSum("select ifnull(sum(final_amount),0) from deals where status='Completed'");
        lblRevenue.setText("₹"+String.format("%,d",revenue));
    }

    void loadPropertyStatusChart(){
        piePropertyStatus.getData().clear();
        try{
            PreparedStatement pst=con.prepareStatement("select status,count(*) from property group by status");
            ResultSet res=pst.executeQuery();
            while(res.next()){
                piePropertyStatus.getData().add(
                        new PieChart.Data(res.getString(1),res.getInt(2))
                );
            }
            piePropertyStatus.setTitle("Property Status");
            piePropertyStatus.setLegendVisible(true);
            piePropertyStatus.setLabelsVisible(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void loadCustomerAnalysisChart() {

        pieCustomer.getData().clear();
        int buyers=getCount("select count(distinct buyer_mobile) from deals");
        int sellers=getCount("select count(distinct seller_mobile) from deals");
        if(buyers>0) {
            pieCustomer.getData().add(new PieChart.Data("Buyers",buyers));
        }
        if(sellers>0) {
            pieCustomer.getData().add(new PieChart.Data("Seller",sellers));
        }
        pieCustomer.setTitle("Customer Analysis");
    }

    void loadDealAnalysisChart() {
        barDealStatus.getData().clear();
        XYChart.Series<String,Number> series=new XYChart.Series<>();
        try {
            PreparedStatement pst=con.prepareStatement("select status,count(*) from deals group by status order by FIELD(status,'Completed','Ongoing','Cancelled')");
            ResultSet rs=pst.executeQuery();
            while(rs.next()){
                series.getData().add(new XYChart.Data<>(rs.getString("status"), rs.getInt(2)));
            }
            barDealStatus.getData().add(series);
            javafx.application.Platform.runLater(() -> {
                for (XYChart.Data<String, Number> data : series.getData()) {
                    switch (data.getXValue()) {
                        case "Completed" ->
                                data.getNode().setStyle("-fx-bar-fill:#2196F3;");
                        case "Ongoing" ->
                                data.getNode().setStyle("-fx-bar-fill:#4CAF50;");
                        case "Cancelled" ->
                                data.getNode().setStyle("-fx-bar-fill:#FFC107;");
                    }
                }
            });
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void loadPropertyTypeChart(){
        barPropertyType.getData().clear();
        XYChart.Series<String,Number> series=new XYChart.Series<>();
        series.setName("Properties");

        try{
            PreparedStatement pst=con.prepareStatement("select property_type,count(*) from property group by property_type order by FIELD(property_type,'Residential','Commerical','Agricultural') ");
            ResultSet res=pst.executeQuery();
            while (res.next()){
                series.getData().add(new XYChart.Data<>(res.getString("property_type"), res.getInt(2)));
            }
            barPropertyType.getData().add(series);
            barPropertyType.setLegendVisible(false);
            javafx.application.Platform.runLater(() -> {
                for (XYChart.Data<String, Number> data : series.getData()) {
                    switch (data.getXValue()) {
                        case "Residential" ->
                                data.getNode().setStyle("-fx-bar-fill:#2196F3;");
                        case "Commercial" ->
                                data.getNode().setStyle("-fx-bar-fill:#4CAF50;");
                        case "Agricultural" ->
                                data.getNode().setStyle("-fx-bar-fill:#FFC107;");
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    Connection con=null;
    void doConnect(){
        con= Database_Connection.doConnectToDb();
        if(con==null)
            System.out.println("Connection Error");
        else
            System.out.println("Database Connected Successfully...");

    }

    int getCount(String sql){
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            if(rs.next())
                return rs.getInt(1);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    long getSum(String sql){
        try {

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs=pst.executeQuery();
            if(rs.next())
                return rs.getLong(1);
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
