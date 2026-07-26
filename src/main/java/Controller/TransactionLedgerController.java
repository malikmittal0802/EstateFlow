package Controller;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

import Util.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class TransactionLedgerController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnFetchDetails;

    @FXML
    private Button btnModifyDeal;

    @FXML
    private Button btnSaveDeal;

    @FXML
    private Button btnVerifyBuyer;

    @FXML
    private DatePicker dpDateOfDeal;

    @FXML
    private DatePicker dpRegistryDate;

    @FXML
    private ToggleGroup grpDealStatus;

    @FXML
    private Label lblBuyerStatus;

    @FXML
    private Label lblLookupStatus;

    @FXML
    private RadioButton radCancelled;

    @FXML
    private RadioButton radCompleted;

    @FXML
    private RadioButton radOngoing;

    @FXML
    private TextField txtAdvanceReceived;

    @FXML
    private TextField txtBalanceCommission;

    @FXML
    private TextField txtBalanceDue;

    @FXML
    private TextField txtBuyerContact;

    @FXML
    private TextField txtBuyerName;

    @FXML
    private TextField txtDownPayment;

    @FXML
    private TextField txtFinalAmount;

    @FXML
    private TextField txtPid;

    @FXML
    private TextField txtSellerContact;

    @FXML
    private TextField txtSellerName;

    @FXML
    private TextField txtTotalCommission;

    @FXML
    void doBack(ActionEvent event) {
        SceneSwitcher.switchScene("/view/Dashboard.fxml","EstateFlow - Dashboard",event);
    }

    boolean verified=false;
    int currentDealId = -1;

    void clearDealFields() {
        txtBuyerName.clear();
        txtBuyerContact.clear();
        txtFinalAmount.clear();
        txtDownPayment.clear();
        txtBalanceDue.clear();
        txtTotalCommission.clear();
        txtAdvanceReceived.clear();
        txtBalanceCommission.clear();
        dpDateOfDeal.setValue(null);
        dpRegistryDate.setValue(null);
        verified=false;
    }

    boolean validate() {

        if(txtPid.getText().isBlank()) {
            showWarning("Please enter Property ID.");
            txtPid.requestFocus();
            return false;
        }

        if(txtSellerName.getText().isBlank()) {
            showWarning("Seller details not loaded.");
            txtPid.requestFocus();
            return false;
        }

        if(txtBuyerContact.getText().isBlank()) {
            showWarning("Please enter Buyer Contact.");
            txtBuyerContact.requestFocus();
            return false;
        }

        if(txtBuyerName.getText().isBlank()) {
            showWarning("Please verify Buyer.");
            txtBuyerContact.requestFocus();
            return false;
        }

        if(txtSellerContact.getText().equals(txtBuyerContact.getText())) {
            showWarning("Seller and Buyer cannot be the same person.");
            txtBuyerContact.requestFocus();
            return false;
        }

        if(txtFinalAmount.getText().isBlank()) {
            showWarning("Please enter Final Amount.");
            txtFinalAmount.requestFocus();
            return false;
        }

        if(txtDownPayment.getText().isBlank()) {
            showWarning("Please enter Down Payment.");
            txtDownPayment.requestFocus();
            return false;
        }
        long finalAmount=Long.parseLong(txtFinalAmount.getText());
        long downPayment=Long.parseLong(txtDownPayment.getText());

        if(downPayment>finalAmount){
            showWarning("Down Payment cannot be greater than Final Amount.");
            txtDownPayment.requestFocus();
            return false;
        }

        if(txtTotalCommission.getText().isBlank()) {
            showWarning("Please enter Total Commission.");
            txtTotalCommission.requestFocus();
            return false;
        }

        if(txtAdvanceReceived.getText().isBlank()) {
            showWarning("Please enter Advance Received.");
            txtAdvanceReceived.requestFocus();
            return false;
        }

        if(dpDateOfDeal.getValue() == null) {
            showWarning("Please select Deal Date.");
            dpDateOfDeal.requestFocus();
            return false;
        }

        if(grpDealStatus.getSelectedToggle() == null) {
            showWarning("Please select Deal Status.");
            return false;
        }


        long totalCommission = Long.parseLong(txtTotalCommission.getText());
        long advanceReceived = Long.parseLong(txtAdvanceReceived.getText());

        if (advanceReceived > totalCommission) {
            showWarning("Advance Received cannot be greater than Total Commission.");
            txtAdvanceReceived.requestFocus();
            return false;
        }

        if (radCompleted.isSelected() && dpRegistryDate.getValue() == null) {
            showWarning("Please select Registry Date.");
            dpRegistryDate.requestFocus();
            return false;
        }

        if(!verified){
            showWarning("Please Verify Buyer details.");
            return false;
        }

        try {
            dpDateOfDeal.getConverter().fromString(dpDateOfDeal.getEditor().getText());
        }catch (Exception e) {
            showWarning("Invalid Deal Date.");
            dpDateOfDeal.requestFocus();
            return false;
        }

        if(!dpRegistryDate.getEditor().getText().isBlank()) {
            try {
                dpRegistryDate.getConverter().fromString(dpRegistryDate.getEditor().getText());
            }catch (Exception e) {
                showWarning("Invalid Registry Date.");
                dpRegistryDate.requestFocus();
                return false;
            }
        }

        if(dpDateOfDeal.getValue().isAfter(LocalDate.now())){
            showWarning("Deal Date cannot be in the future.");
            dpDateOfDeal.requestFocus();
            return false;
        }

        if (radCompleted.isSelected()) {
            if (dpRegistryDate.getValue().isAfter(LocalDate.now())) {
                showWarning("Registry Date cannot be in the future.");
                dpRegistryDate.requestFocus();
                return false;
            }
        }

        if (radCompleted.isSelected()) {
            if (dpRegistryDate.getValue().isBefore(dpDateOfDeal.getValue())) {
                showWarning("Registry Date cannot be before Deal Date.");
                dpRegistryDate.requestFocus();
                return false;
            }
        }

        return true;
    }
    @FXML
    void doFetchDetails(ActionEvent event) {
        String pid=txtPid.getText().trim();
        if (pid.isEmpty()) {
            showWarning("Please enter Property ID.");
            txtPid.requestFocus();
            return;
        }
        try{
            PreparedStatement pst=con.prepareStatement(
                    "SELECT p.status,c.name,c.mobile from property p join customer c on p.mobile=c.mobile where p.pid=?"
            );
            pst.setInt(1,Integer.parseInt(pid));
            ResultSet rs=pst.executeQuery();
            if(!rs.next()){
                showWarning("Property not found.");
                return;
            }
            String status=rs.getString("status");
            if(status.equals("Sold")){
                showWarning("This property has already been sold.");
                clearDealFields();
                btnSaveDeal.setDisable(true);
                btnModifyDeal.setDisable(true);
                return;
            }

            txtSellerName.setText(rs.getString("name"));
            txtSellerContact.setText(rs.getString("mobile"));

            PreparedStatement pst2=con.prepareStatement(
                    "SELECT * from deals where pid=? and status='Ongoing'"
            );
            pst2.setInt(1,Integer.parseInt(pid));
            rs= pst2.executeQuery();
            if(rs.next()){

                currentDealId = rs.getInt("deal_id");
                txtBuyerContact.setText(rs.getString("buyer_mobile"));
                txtBuyerName.setText(rs.getString("buyer_name"));
                txtFinalAmount.setText(rs.getString("final_amount"));
                txtDownPayment.setText(rs.getString("down_payment"));
                txtBalanceDue.setText(rs.getString("balance_due"));
                txtTotalCommission.setText(rs.getString("total_commission"));
                txtAdvanceReceived.setText(rs.getString("adv_received"));
                txtBalanceCommission.setText(rs.getString("bal_comm"));
                dpDateOfDeal.setValue(rs.getDate("deal_date").toLocalDate());
                if (rs.getDate("registry_date")!= null)
                    dpRegistryDate.setValue(rs.getDate("registry_date").toLocalDate());
                else
                    dpRegistryDate.setValue(null);

                String dealstatus = rs.getString("status");
                if(dealstatus.equalsIgnoreCase("Ongoing")){
                    radOngoing.setSelected(true);
                    dpRegistryDate.setValue(null);
                    dpRegistryDate.setDisable(true);
                }
                else if(dealstatus.equalsIgnoreCase("Completed"))
                    radCompleted.setSelected(true);
                else
                    radCancelled.setSelected(true);

                verified = true;
                btnSaveDeal.setDisable(true);
                btnModifyDeal.setDisable(false);
            }else{
                clearDealFields();
                btnSaveDeal.setDisable(false);
                btnModifyDeal.setDisable(true);
                radOngoing.setSelected(true);
            }
        }catch (SQLException e){
            e.printStackTrace();
            showWarning(e.getMessage());
        }
    }

    void updatePropertyStatus() {
        try {
            String propertyStatus;
            if (radOngoing.isSelected())
                propertyStatus = "Under Deal";
            else if (radCompleted.isSelected())
                propertyStatus = "Sold";
            else
                propertyStatus = "Available";
            PreparedStatement pst = con.prepareStatement("UPDATE property SET status=? WHERE pid=?");
            pst.setString(1, propertyStatus);
            pst.setInt(2, Integer.parseInt(txtPid.getText()));
            pst.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void doModifyDeal(ActionEvent event) {
        if(!validate())
            return;
        try{
            con.setAutoCommit(false);
            PreparedStatement pst=con.prepareStatement(
              "UPDATE deals SET buyer_name=?,buyer_mobile=?,final_amount=?,down_payment=?,balance_due=?," +
                      "deal_date=?,registry_date=?,total_commission=?,adv_received=?,bal_comm=?, status=? " +
                      "WHERE deal_id=?");
            pst.setString(1, txtBuyerName.getText());
            pst.setString(2, txtBuyerContact.getText());
            pst.setLong(3, Long.parseLong(txtFinalAmount.getText()));
            pst.setLong(4, Long.parseLong(txtDownPayment.getText()));
            pst.setLong(5, Long.parseLong(txtBalanceDue.getText()));
            pst.setDate(6, Date.valueOf(dpDateOfDeal.getValue()));
            if (dpRegistryDate.getValue() == null)
                pst.setNull(7, Types.DATE);
            else
                pst.setDate(7, Date.valueOf(dpRegistryDate.getValue()));

            pst.setLong(8, Long.parseLong(txtTotalCommission.getText()));
            pst.setLong(9, Long.parseLong(txtAdvanceReceived.getText()));
            pst.setLong(10, Long.parseLong(txtBalanceCommission.getText()));
            RadioButton rb=(RadioButton)grpDealStatus.getSelectedToggle();
            pst.setString(11,rb.getText());
            pst.setInt(12, currentDealId);
            int count = pst.executeUpdate();
            con.commit();
            if(count>0) {
                updatePropertyStatus();
                new Thread(this::sendDealEmails).start();
                showmsg("Deal Updated Successfully.");
            }else{
                showWarning("No deal found to update.");
            }
        }catch(Exception e) {
            e.printStackTrace();
            showWarning(e.getMessage());
        }finally{
            try{
                con.setAutoCommit(true);
            }catch(SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    void doNew(ActionEvent event) {
        txtPid.clear();
        txtSellerName.clear();
        txtSellerContact.clear();
        txtBuyerName.clear();
        txtBuyerContact.clear();
        txtFinalAmount.clear();
        txtDownPayment.clear();
        txtBalanceDue.clear();
        txtTotalCommission.clear();
        txtAdvanceReceived.clear();
        txtBalanceCommission.clear();
        dpDateOfDeal.setValue(null);
        dpRegistryDate.setValue(null);
        radOngoing.setSelected(true);
        dpRegistryDate.setDisable(true);
        btnSaveDeal.setDisable(false);
        btnModifyDeal.setDisable(true);
        verified=false;
        currentDealId = -1;
        txtPid.requestFocus();
    }

    @FXML
    void doSaveDeal(ActionEvent event) {
        if(!validate()){
            return;
        }
        try{
            con.setAutoCommit(false);
            PreparedStatement pst=con.prepareStatement(
                    "insert into deals (pid,seller_name,seller_mobile,buyer_name,buyer_mobile,final_amount,down_payment," +
                            "balance_due,deal_date,registry_date,total_commission,adv_received,bal_comm,status) " +
                            "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pst.setInt(1, Integer.parseInt(txtPid.getText()));
            pst.setString(2, txtSellerName.getText());
            pst.setString(3, txtSellerContact.getText());
            pst.setString(4, txtBuyerName.getText());
            pst.setString(5, txtBuyerContact.getText());
            pst.setLong(6, Long.parseLong(txtFinalAmount.getText()));
            pst.setLong(7, Long.parseLong(txtDownPayment.getText()));
            pst.setLong(8, Long.parseLong(txtBalanceDue.getText()));
            pst.setDate(9, Date.valueOf(dpDateOfDeal.getValue()));
            if (dpRegistryDate.getValue()==null)
                pst.setNull(10, java.sql.Types.DATE);
            else
                pst.setDate(10, Date.valueOf(dpRegistryDate.getValue()));
            pst.setLong(11, Long.parseLong(txtTotalCommission.getText()));
            pst.setLong(12, Long.parseLong(txtAdvanceReceived.getText()));
            pst.setLong(13, Long.parseLong(txtBalanceCommission.getText()));
            RadioButton rb=(RadioButton)grpDealStatus.getSelectedToggle();
            pst.setString(14, rb.getText());
            pst.executeUpdate();
            updatePropertyStatus();
            con.commit();
            showmsg("Deal Saved Successfully.");
            new Thread(this::sendDealEmails).start();
            btnSaveDeal.setDisable(true);
            btnModifyDeal.setDisable(false);
        }catch (SQLException e){
            System.out.println(e.getMessage());
            showWarning("Unable to save deal.\n"+e.getMessage());
        }finally{
            try{
                con.setAutoCommit(true);
            }catch(SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @FXML
    void doVerifyBuyer(ActionEvent event) {
        if(txtBuyerContact.getText().equals(txtSellerContact.getText())){
            showWarning("Seller and Buyer cannot be the same person.");
            txtBuyerContact.clear();
            txtBuyerName.clear();
            txtBuyerContact.requestFocus();
            return;
        }

        String mob=txtBuyerContact.getText().trim();
        if(mob.isBlank()){
            showWarning("Please enter buyer mobile number.");
            txtBuyerContact.requestFocus();
            return;
        }
        try{
            PreparedStatement pst=con.prepareStatement(
                    "select name from customer where mobile=?"
            );
            pst.setString(1,mob);
            ResultSet rs= pst.executeQuery();
            if(rs.next()){
                txtBuyerName.setText(rs.getString("name"));
                verified=true;
                showmsg("Buyer verified successfully.");
                txtFinalAmount.requestFocus();
            }else{
                verified=false;
                txtBuyerName.clear();
                showWarning("Buyer not found.\nPlease register the customer first.");
                txtBuyerContact.requestFocus();
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    void calBalDue(){
        try{
            String FAmt=txtFinalAmount.getText().trim();
            String DPay=txtDownPayment.getText().trim();
            if(FAmt.isBlank() || DPay.isBlank()){
                txtBalanceDue.clear();
                return;
            }
            long FinalAmt=Long.parseLong(FAmt);
            long DownPay=Long.parseLong(DPay);
            if(DownPay>FinalAmt) {
                txtBalanceDue.clear();
                return;
            }
            txtBalanceDue.setText(String.valueOf(FinalAmt-DownPay));
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
        }
    }

    void calBalComm(){
        try{
            String Tcomm=txtTotalCommission.getText().trim();
            String Adv=txtAdvanceReceived.getText().trim();
            if(Tcomm.isBlank() || Adv.isBlank()){
                txtBalanceCommission.clear();
                return;
            }
            long TotalComm=Long.parseLong(Tcomm);
            long Advance=Long.parseLong(Adv);
            if(Advance>TotalComm) {
                txtBalanceCommission.clear();
                return;
            }
            txtBalanceCommission.setText(String.valueOf(TotalComm-Advance));
        }catch(NumberFormatException e){
            System.out.println(e.getMessage());
        }
    }

    Connection con;
    void doconnect(){
        con= Database_Connection.doConnectToDb();
        if(con==null)
            System.out.println("Connection Error");
        else
            System.out.println("Database Connected Successfully...");
    }

    void doformat(){
        Formats.allowMobileOnly(txtSellerContact);
        Formats.allowMobileOnly(txtBuyerContact);
        Formats.allowNumbersOnly(txtFinalAmount);
        Formats.allowNumbersOnly(txtDownPayment);
        Formats.allowNumbersOnly(txtBalanceDue);
        Formats.allowNumbersOnly(txtTotalCommission);
        Formats.allowNumbersOnly(txtAdvanceReceived);
        Formats.allowNumbersOnly(txtBalanceCommission);
        dpRegistryDate.setDisable(true);
//        txtBalanceDue.setEditable(false);
//        txtBalanceCommission.setEditable(false);
        txtFinalAmount.textProperty().addListener(((obs, oldVal, newV) -> calBalDue()));
        txtDownPayment.textProperty().addListener((obs,oldval,newval)->calBalDue());
        txtTotalCommission.textProperty().addListener(((obs, oldVal, newV) -> calBalComm()));
        txtAdvanceReceived.textProperty().addListener((obs,oldval,newval)->calBalComm());
        grpDealStatus.selectedToggleProperty().addListener((observable,oldValue,newValue) ->{
            dpRegistryDate.setDisable(!radCompleted.isSelected());
            if(!radCompleted.isSelected()) {
                dpRegistryDate.setValue(null);
            }
        } );

        txtBuyerContact.textProperty().addListener((obs,oldVal,newVal)->{
            verified=false;
            txtBuyerName.clear();
        });
    }

    @FXML
    void initialize() {
        doconnect();
        doformat();
        btnModifyDeal.setDisable(true);
        txtPid.requestFocus();
    }

    void showWarning(String msg){
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.initOwner(txtPid.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    void showmsg(String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(txtPid.getScene().getWindow());
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void sendDealEmails() {

        try {
            PreparedStatement pst = con.prepareStatement(
                    "SELECT c1.email seller_email, c2.email buyer_email FROM customer c1, customer c2 WHERE c1.mobile=? AND c2.mobile=?"
            );
            pst.setString(1, txtSellerContact.getText());
            pst.setString(2, txtBuyerContact.getText());
            ResultSet rs = pst.executeQuery();
            if (!rs.next())
                return;
            String sellerEmail = rs.getString("seller_email");
            String buyerEmail = rs.getString("buyer_email");
            String sellerName = txtSellerName.getText();
            String buyerName = txtBuyerName.getText();
            String status = ((RadioButton) grpDealStatus.getSelectedToggle()).getText();
            boolean sellerSent = false;
            boolean buyerSent = false;
            switch (status) {
                case "Ongoing":
                    sellerSent = EmailService.sendSellerDealOngoingEmail(
                            sellerEmail,
                            sellerName,
                            txtPid.getText(),
                            buyerName,
                            txtFinalAmount.getText(),
                            txtAdvanceReceived.getText(),
                            txtBalanceCommission.getText(),
                            dpDateOfDeal.getValue().toString()
                    );

                    buyerSent = EmailService.sendBuyerDealOngoingEmail(
                            buyerEmail,
                            buyerName,
                            txtPid.getText(),
                            sellerName,
                            txtFinalAmount.getText(),
                            txtDownPayment.getText(),
                            txtBalanceDue.getText(),
                            dpDateOfDeal.getValue().toString()
                    );
                    break;

                case "Completed":
                    sellerSent = EmailService.sendSellerDealCompletedEmail(
                            sellerEmail,
                            sellerName,
                            txtPid.getText(),
                            buyerName,
                            txtFinalAmount.getText(),
                            txtTotalCommission.getText(),
                            txtAdvanceReceived.getText(),
                            txtBalanceCommission.getText(),
                            dpRegistryDate.getValue().toString()
                    );

                    buyerSent = EmailService.sendBuyerDealCompletedEmail(
                            buyerEmail,
                            buyerName,
                            txtPid.getText(),
                            sellerName,
                            txtFinalAmount.getText(),
                            txtDownPayment.getText(),
                            txtBalanceDue.getText(),
                            dpRegistryDate.getValue().toString()
                    );
                    break;

                case "Cancelled":
                    String cancelDate = LocalDate.now().toString();
                    sellerSent = EmailService.sendSellerDealCancelledEmail(
                            sellerEmail,
                            sellerName,
                            txtPid.getText(),
                            buyerName,
                            txtFinalAmount.getText(),
                            cancelDate
                    );
                    buyerSent = EmailService.sendBuyerDealCancelledEmail(
                            buyerEmail,
                            buyerName,
                            txtPid.getText(),
                            sellerName,
                            txtFinalAmount.getText(),
                            cancelDate
                    );
                    break;
            }

            boolean finalSellerSent = sellerSent;
            boolean finalBuyerSent = buyerSent;
            javafx.application.Platform.runLater(() -> {
                Stage stage = (Stage) txtPid.getScene().getWindow();
                if (finalSellerSent && finalBuyerSent) {
                    Toast.success(stage, "Emails Sent", "Seller and Buyer have been notified.");
                } else if (finalSellerSent || finalBuyerSent) {
                    Toast.warning(stage, "Partial Success", "One email could not be sent.");
                } else {
                    Toast.error(stage, "Email Failed", "Unable to send deal emails.");
                }

            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
