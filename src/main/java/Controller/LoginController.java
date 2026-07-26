package Controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import Util.Database_Connection;
import Util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnEnter;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;

    boolean validate(){
        if (txtUsername.getText().trim().isEmpty()){
            showWarning("Enter Username");
            txtUsername.requestFocus();
            return false;
        }

        if (txtPassword.getText().isEmpty()) {
            showWarning("Enter Password");
            txtPassword.requestFocus();
            return false;
        }
        return true;
    }

    @FXML
    void doLogin(ActionEvent event) {
        if(!validate())
            return;

        try{
            PreparedStatement pst=con.prepareStatement("SELECT * from users where username=? and password=?");
            pst.setString(1,txtUsername.getText().trim());
            pst.setString(2,txtPassword.getText());
            ResultSet res= pst.executeQuery();
            if(res.next()){
                SceneSwitcher.switchScene("/view/Dashboard.fxml","EstateFlow - Dashboard",event);
            }else{
                showWarning("Invalid Username or Password");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        doConnect();
    }

    Connection con=null;
    void doConnect(){
        con= Database_Connection.doConnectToDb();
        if(con==null)
            System.out.println("Connection Error");
        else
            System.out.println("Database Connected Successfully...");

    }

    void showWarning(String msg){
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.initOwner(txtUsername.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

}
