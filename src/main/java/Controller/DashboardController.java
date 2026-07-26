package Controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import Util.Database_Connection;
import Util.SceneSwitcher;
import com.example.estateflow.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnLogout;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private Label lblTotalProperties;

    @FXML
    private Label lblTotalDeals;

    @FXML
    void doLogout(ActionEvent event) {
        SceneSwitcher.switchScene("/view/Login.fxml","EstateFlow",event);
    }

    @FXML
    void openAnalysis(MouseEvent event) {
        SceneSwitcher.switchScene("/view/Analysis.fxml","EstateFlow - Analysis",event);
    }

    @FXML
    void openCustomerMaster(MouseEvent event) {
        SceneSwitcher.switchScene("/view/CustomerMaster.fxml","EstateFlow - Customer Master",event);
    }

    @FXML
    void openViewCustomers(MouseEvent event) {
        SceneSwitcher.switchScene("/view/CustomerView.fxml","EstateFlow - Customer View",event);
    }

    @FXML
    void openViewDeals(MouseEvent event) {
        SceneSwitcher.switchScene("/view/DealsView.fxml","EstateFlow - Deals View",event);
    }

    @FXML
    void openPropertyMaster(MouseEvent event) {
        SceneSwitcher.switchScene("/view/PropertyMaster.fxml","EstateFlow - Property Master",event);
    }

    @FXML
    void openPropertyView(MouseEvent event) {
        SceneSwitcher.switchScene("/view/PropertyView.fxml","EstateFlow - Property View",event);
    }

    @FXML
    void openTransactionLedger(MouseEvent event) {
        SceneSwitcher.switchScene("/view/TransactionLedger.fxml","EstateFlow - Transaction Ledger",event);
    }

    @FXML
    void initialize() {
        doConnect();
        loadTotalCustomers();
        loadAvailableProperties();
        loadTotalDeals();
    }

    void loadTotalCustomers(){
        try{
            PreparedStatement pst=con.prepareStatement("select count(*) from customer");
            ResultSet res = pst.executeQuery();
            if(res.next()){
                lblTotalCustomers.setText(res.getString(1));
            }
            res.close();
            pst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void loadAvailableProperties(){
        try{
            PreparedStatement pst=con.prepareStatement("select count(*) from property where status='Available' ");
            ResultSet res = pst.executeQuery();
            if(res.next()){
                lblTotalProperties.setText(res.getString(1));
            }
            res.close();
            pst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void loadTotalDeals(){
        try{
            PreparedStatement pst=con.prepareStatement("select count(*) from deals where status='Completed'");
            ResultSet res = pst.executeQuery();
            if(res.next()){
                lblTotalDeals.setText(res.getString(1));
            }
            res.close();
            pst.close();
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

}
