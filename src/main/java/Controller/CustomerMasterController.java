package Controller;

import java.io.File;

import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.sql.*;
import java.util.Optional;
import java.util.ResourceBundle;
import Util.Database_Connection;
import Util.EmailService;
import Util.SceneSwitcher;
import Util.Toast;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import org.controlsfx.control.Notifications;

public class CustomerMasterController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnBrowseAadhaar;

    @FXML
    private Button btnBrowseCustomer;

    @FXML
    private Button btnBrowsePan;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private VBox customerPlaceholder;

    @FXML
    private VBox panPlaceholder;

    @FXML
    private VBox aadhaarPlaceholder;

    @FXML
    private ComboBox<String> cmbCustomerType;

    @FXML
    private ImageView imgAadhaar;

    @FXML
    private ImageView imgCustomer;

    @FXML
    private ImageView imgPan;

    @FXML
    private TextField txtAadhaar;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtMobile;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPan;

    @FXML
    private TextField txtSearchMobile;

    @FXML
    private TextField txtState;

    @FXML
    private Button btnBack;

    @FXML
    private void doBack(ActionEvent event) {
        SceneSwitcher.switchScene("/view/Dashboard.fxml","EstateFlow - Dashboard",event);
    }

    File adhaarpicref;
    File panpicref;
    File customerpicref;

    File chooseImage(ImageView imgview,VBox placeholder){
        FileChooser chooser=new FileChooser();
        chooser.setTitle("Choose Image");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("All images","*.png","*.jpg","*.jpeg")
        );
        File file=chooser.showOpenDialog(imgview.getScene().getWindow());
        if(file!=null){
            long maxSize=2*1024*1024;
            if(file.length()>maxSize){
                showWarning("Image size should not exceed 2 MB.");
                return null;
            }
            imgview.setImage(new Image(file.toURI().toString()));
            placeholder.setVisible(false);
        }
        return file;
    }
    @FXML
    void doBrowseAadhaar(ActionEvent event){
        adhaarpicref=chooseImage(imgAadhaar,aadhaarPlaceholder);
    }

    @FXML
    void doBrowseCustomer(ActionEvent event) {
        customerpicref=chooseImage(imgCustomer,customerPlaceholder);
    }

    @FXML
    void doBrowsePan(ActionEvent event) {
        panpicref=chooseImage(imgPan,panPlaceholder);
    }

    @FXML
    void doClear(ActionEvent event) {
        txtAadhaar.clear();
        txtMobile.clear();
        txtName.clear();
        txtEmail.clear();
        txtSearchMobile.clear();
        txtCity.clear();
        txtPan.clear();
        txtState.clear();
        txtAddress.clear();
        imgAadhaar.setImage(null);
        imgCustomer.setImage(null);
        imgPan.setImage(null);
        aadhaarPlaceholder.setVisible(true);
        panPlaceholder.setVisible(true);
        customerPlaceholder.setVisible(true);
        cmbCustomerType.setValue(null);
        customerpicref=null;
        panpicref=null;
        adhaarpicref=null;
        btnSave.setDisable(false);
        txtMobile.setDisable(false);
        txtMobile.requestFocus();
    }

    @FXML
    void doDelete(ActionEvent event) {
        String mob=txtMobile.getText().trim();
        String customerName = txtName.getText();
        String customerEmail = txtEmail.getText();
        if(mob.length()!=10){
            showWarning("Enter valid Mobile Number");
            txtMobile.requestFocus();
            return ;
        }
        Alert alert=new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(txtMobile.getScene().getWindow());
        alert.setTitle("Delete Customer");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to delete this customer?");
        Optional<ButtonType> result=alert.showAndWait();
        if(result.isPresent() && result.get()==ButtonType.OK){
            try{
                PreparedStatement pst=con.prepareStatement("DELETE from customer where mobile=?");
                pst.setString(1,mob);
                int rows=pst.executeUpdate();
                if(rows>0){
                    new Thread(() -> {
                        boolean sent=EmailService.sendCustomerDeletionEmail(customerName,customerEmail);
                        Platform.runLater(() -> {
                            Stage stage = (Stage) txtMobile.getScene().getWindow();
                            if (sent){
                                Toast.success(stage,"Email Sent","Deletion confirmation email has been sent successfully.");
                            }else{
                                Toast.error(stage,"Email Not Sent","Unable to send the deletion confirmation email.");
                            }
                        });
                    }).start();
                    showmsg("Customer Deleted Successfully");
                    doClear(null);
                }else{
                    showWarning("Customer Not Found");
                }
            }catch (SQLException e){
                e.printStackTrace();
                showWarning("Unable to delete customer.");
            }
        }
    }

    boolean validate(){
        String mob=txtMobile.getText().trim();
        if(mob.length()!=10){
            showWarning("Enter valid Mobile Number");
            txtMobile.requestFocus();
            return false;
        }

        String name=txtName.getText().trim();
        if(name.isBlank()){
            showWarning("Enter Customer name");
            txtName.requestFocus();
            return false;
        }

        String mail=txtEmail.getText().trim();
        if(!mail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            showWarning("Enter valid Email ID");
            txtEmail.requestFocus();
            return false;
        }

        String ano=txtAadhaar.getText().trim();
        if(ano.length()!=12){
            showWarning("Enter valid Aadhaar Number");
            txtAadhaar.requestFocus();
            return false;
        }

        String ctype=cmbCustomerType.getSelectionModel().getSelectedItem();
        if(ctype==null){
            showWarning("Select Customer type");
            cmbCustomerType.requestFocus();
            return false;
        }

        String city=txtCity.getText().trim();
        if(city.isBlank()){
            showWarning("Enter City");
            txtCity.requestFocus();
            return false;
        }

        String pno=txtPan.getText().trim().toUpperCase();
        txtPan.setText(pno);
        if(!pno.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}")){
            showWarning("Enter valid PAN Number");
            txtPan.requestFocus();
            return false;

        }
        String state=txtState.getText().trim();
        if(state.isBlank()){
            showWarning("Enter State");
            txtState.requestFocus();
            return false;
        }

        String addr=txtAddress.getText().trim();
        if(addr.isBlank()){
            showWarning("Enter Address");
            txtAddress.requestFocus();
            return false;
        }
        return true;
    }

    @FXML
    void doSave(ActionEvent event) {
        if(!validate()){
            return;
        }
        if(customerpicref == null || panpicref == null || adhaarpicref == null){
            showWarning("Please select all images.");
            return;
        }
        try{
            PreparedStatement check = con.prepareStatement("SELECT * FROM customer WHERE mobile = ?");
            check.setString(1,txtMobile.getText().trim());
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                showWarning("Mobile No. already exists.");
                txtSearchMobile.setText(txtMobile.getText().trim());
                doSearch(null);
                return;
            }
            String mob=txtMobile.getText().trim();
            String name=txtName.getText().trim();
            String mail=txtEmail.getText().trim();
            String ano=txtAadhaar.getText().trim();
            String ctype=cmbCustomerType.getSelectionModel().getSelectedItem();
            String city=txtCity.getText().trim();
            String pno=txtPan.getText().trim().toUpperCase();
            String state=txtState.getText().trim();
            String addr=txtAddress.getText().trim();

            File cpic=new File(customerpicref.getAbsolutePath());
            FileInputStream stream1=new FileInputStream(cpic);

            File ppic=new File(panpicref.getAbsolutePath());
            FileInputStream stream2=new FileInputStream(ppic);

            File apic=new File(adhaarpicref.getAbsolutePath());
            FileInputStream stream3=new FileInputStream(apic);

            PreparedStatement pst=con.prepareStatement(
                    "insert into customer " +
                            "(mobile,name,email,ano,ctype,city,pno,state,address,pic,pcard,acard,registration_date)" +
                            " values(?,?,?,?,?,?,?,?,?,?,?,?,current_date)");
            pst.setString(1,mob);
            pst.setString(2,name);
            pst.setString(3,mail);
            pst.setString(4,ano);
            pst.setString(5,ctype);
            pst.setString(6,city);
            pst.setString(7,pno);
            pst.setString(8,state);
            pst.setString(9,addr);
            pst.setBinaryStream(10,(InputStream) stream1,(int)cpic.length());
            pst.setBinaryStream(11,(InputStream) stream2,(int)ppic.length());
            pst.setBinaryStream(12,(InputStream) stream3,(int)apic.length());
            int rows=pst.executeUpdate();
            if(rows>0){
                new Thread(() -> {
                    boolean sent = EmailService.sendWelcomeEmail(mail,name,mob,ctype);
                    Platform.runLater(() -> {
                        Stage stage = (Stage) txtMobile.getScene().getWindow();
                        if (sent) {
                            Toast.success(stage,"Welcome Email Sent","A welcome email has been sent successfully.");
                        }else {
                            Toast.error(stage,"Email Not Sent","Unable to send the welcome email.");
                        }
                    });
                }).start();
                showmsg("Customer Saved Successfully");
                doClear(null);
            }else{
                showWarning("Some error ocurred!");
            }
        }catch(SQLIntegrityConstraintViolationException e){
            showWarning("Email,Aadhaar or PAN already exists.");
            e.printStackTrace();
        }catch(Exception e){
            showWarning("Unable to save customer.");
            e.printStackTrace();
        }
    }

    @FXML
    void doSearch(ActionEvent event) {
        String mob=txtSearchMobile.getText().trim();
        if(mob.length()!=10){
            showWarning("Enter valid Mobile Number");
            txtSearchMobile.requestFocus();
            return;
        }
        try{
            PreparedStatement pst=con.prepareStatement("SELECT * from customer where mobile=?");
            pst.setString(1,mob);
            ResultSet res=pst.executeQuery();
            if(res.next()){
                txtMobile.setText(res.getString("mobile"));
                txtName.setText(res.getString("name"));
                txtEmail.setText(res.getString("email"));
                txtAadhaar.setText(res.getString("ano"));
                cmbCustomerType.setValue(res.getString("ctype"));
                txtCity.setText(res.getString("city"));
                txtPan.setText(res.getString("pno"));
                txtState.setText(res.getString("state"));
                txtAddress.setText(res.getString("address"));

                InputStream stream1=res.getBinaryStream("pic");
                if(stream1!=null){
                    imgCustomer.setImage(new Image(stream1));
                    customerPlaceholder.setVisible(false);
                }


                InputStream stream2=res.getBinaryStream("pcard");
                if(stream2!=null){
                    imgPan.setImage(new Image(stream2));
                    panPlaceholder.setVisible(false);
                }

                InputStream stream3=res.getBinaryStream("acard");
                if(stream3!=null){
                    imgAadhaar.setImage(new Image(stream3));
                    aadhaarPlaceholder.setVisible(false);
                }

                btnSave.setDisable(true);
                txtMobile.setDisable(true);
                txtName.requestFocus();
            }else{
                showWarning("No Customer Found!");
                doClear(null);
                txtSearchMobile.requestFocus();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    void doUpdate(ActionEvent event) {

        if(!validate()){
            return;
        }

        try{
            String sql="update customer set name=?, email=?, ano=?, ctype=?, city=?, pno=?, state=?, address=?";
            if(customerpicref!=null)
                sql+=", pic=?";

            if(panpicref!=null)
                sql+=", pcard=?";

            if(adhaarpicref!=null)
                sql+=", acard=?";

            sql+=" where mobile=?";

            PreparedStatement pst=con.prepareStatement(sql);
            int i = 1;
            pst.setString(i++, txtName.getText().trim());
            pst.setString(i++, txtEmail.getText().trim());
            pst.setString(i++, txtAadhaar.getText().trim());
            pst.setString(i++, cmbCustomerType.getValue());
            pst.setString(i++, txtCity.getText().trim());
            pst.setString(i++, txtPan.getText().trim().toUpperCase());
            pst.setString(i++, txtState.getText().trim());
            pst.setString(i++, txtAddress.getText().trim());

            if (customerpicref != null) {
                FileInputStream stream1 = new FileInputStream(customerpicref);
                pst.setBinaryStream(i++,stream1,(int) customerpicref.length());
            }

            if (panpicref != null) {
                FileInputStream stream2 = new FileInputStream(panpicref);
                pst.setBinaryStream(i++, stream2, (int) panpicref.length());
            }

            if (adhaarpicref != null) {
                FileInputStream stream3 = new FileInputStream(adhaarpicref);
                pst.setBinaryStream(i++, stream3, (int) adhaarpicref.length());
            }
            pst.setString(i, txtMobile.getText().trim());
            int rows = pst.executeUpdate();
            if (rows > 0) {
                showmsg("Customer Updated Successfully");
                doClear(null);
            } else {
                showWarning("Customer Not Found");
            }
            pst.close();
        }
        catch (SQLIntegrityConstraintViolationException e) {
            showWarning("Email, Aadhaar or PAN already exists.");
        }
        catch (Exception e) {
            e.printStackTrace();
            showWarning("Unable to update customer.");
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
    @FXML
    void initialize() {
        cmbCustomerType.getItems().addAll("Buyer","Seller","Both");
        cmbCustomerType.setPromptText("Select type");
        doConnect();
        txtMobile.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,10}")) {
                return change;
            }
            return null;
        }));
        txtSearchMobile.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,10}")) {
                return change;
            }
            return null;
        }));
        txtAadhaar.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,12}")) {
                return change;
            }
            return null;
        }));
    }

    void showWarning(String msg){
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.initOwner(txtMobile.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    void showmsg(String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(txtMobile.getScene().getWindow());
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

}
