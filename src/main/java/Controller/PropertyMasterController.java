package Controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

import Util.Database_Connection;
import Util.EmailService;
import Util.SceneSwitcher;
import Util.Toast;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class PropertyMasterController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnBrowsePropertyPic1;

    @FXML
    private Button btnBrowsePropertyPic2;

    @FXML
    private Button btnBrowsePropertyPic3;

    @FXML
    private Button btnClearProperty;

    @FXML
    private Button btnFetch;

    @FXML
    private Button btnListNow;

    @FXML
    private Button btnRemoveListing;

    @FXML
    private Button btnUpdateDetails;

    @FXML
    private Button btnNew;

    @FXML
    private ComboBox<String> cmbApprovedBy;

    @FXML
    private ComboBox<String> cmbFacing;

    @FXML
    private ComboBox<String> cmbListedProperties;

    @FXML
    private ToggleGroup grpConstructionType;

    @FXML
    private ToggleGroup grpPropertyType;

    @FXML
    private ImageView imgPropertyPic1;

    @FXML
    private ImageView imgPropertyPic2;

    @FXML
    private ImageView imgPropertyPic3;

    @FXML
    private VBox propertyPic1Placeholder;

    @FXML
    private VBox propertyPic2Placeholder;

    @FXML
    private VBox propertyPic3Placeholder;

    @FXML
    private RadioButton radAgricultural;

    @FXML
    private RadioButton radCommercial;

    @FXML
    private RadioButton radConstructed;

    @FXML
    private RadioButton radPlot;

    @FXML
    private RadioButton radResidential;

    @FXML
    private TextField txtArea;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtFront;

    @FXML
    private TextField txtLeft;

    @FXML
    private TextField txtLocation;

    @FXML
    private TextField txtMobile;

    @FXML
    private TextArea txtOtherInfo;

    @FXML
    private TextField txtPrice;

    @FXML
    private TextField txtRear;

    @FXML
    private TextField txtRight;

    @FXML
    private TextField txtSize;

    @FXML
    private void doBack(ActionEvent event) {
        SceneSwitcher.switchScene("/view/Dashboard.fxml","EstateFlow - Dashboard",event);

    }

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
                imgview.setImage(null);
                placeholder.setVisible(true);
                return null;
            }
            imgview.setImage(new Image(file.toURI().toString()));
            placeholder.setVisible(false);
        }
        return file;
    }

    File pic1ref,pic2ref,pic3ref;
    @FXML
    void doBrowsePropertyPic1(ActionEvent event) {
        pic1ref=chooseImage(imgPropertyPic1,propertyPic1Placeholder);
    }

    @FXML
    void doBrowsePropertyPic2(ActionEvent event) {
        pic2ref=chooseImage(imgPropertyPic2,propertyPic2Placeholder);
    }

    @FXML
    void doBrowsePropertyPic3(ActionEvent event) {
        pic3ref=chooseImage(imgPropertyPic3,propertyPic3Placeholder);
    }


    boolean validate(){

        String mob = txtMobile.getText().trim();
        if(mob.length() != 10){
            showWarning("Enter a valid Mobile Number.");
            txtMobile.requestFocus();
            return false;
        }

        String location = txtLocation.getText().trim();
        if(location.isBlank()){
            showWarning("Enter Property Location.");
            txtLocation.requestFocus();
            return false;
        }

        String area = txtArea.getText().trim();
        if(area.isBlank()){
            showWarning("Enter Area.");
            txtArea.requestFocus();
            return false;
        }

        String city = txtCity.getText().trim();
        if(city.isBlank()){
            showWarning("Enter City.");
            txtCity.requestFocus();
            return false;
        }

        String size = txtSize.getText().trim();
        if(size.isBlank()){
            showWarning("Enter Property Size.");
            txtSize.requestFocus();
            return false;
        }

        if(cmbFacing.getValue() == null){
            showWarning("Select Facing.");
            cmbFacing.requestFocus();
            return false;
        }

        if(cmbApprovedBy.getValue() == null){
            showWarning("Select Approval Authority.");
            cmbApprovedBy.requestFocus();
            return false;
        }

        String price = txtPrice.getText().trim();
        if(price.isBlank()){
            showWarning("Enter Expected Price.");
            txtPrice.requestFocus();
            return false;
        }

        if(grpPropertyType.getSelectedToggle() == null){
            showWarning("Select Property Type.");
            return false;
        }

        if(grpConstructionType.getSelectedToggle() == null){
            showWarning("Select Construction Type.");
            return false;
        }



        return true;
    }

    void loadPropertiesDetails(){
        if(cmbListedProperties.getValue()==null){
            return;
        }
        try{
            String sel=cmbListedProperties.getValue();
            int pid=Integer.parseInt(sel.split(" - ")[0]);
            PreparedStatement pst=con.prepareStatement(
                    "SELECT * from property where pid=?"
            );
            pst.setInt(1,pid);
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
                txtLocation.setText(rs.getString("location"));
                txtArea.setText(rs.getString("area"));
                txtCity.setText(rs.getString("city"));
                txtSize.setText(rs.getString("size"));
                txtFront.setText(rs.getString("front_side"));
                txtRear.setText(rs.getString("rear_side"));
                txtLeft.setText(rs.getString("left_side"));
                txtRight.setText(rs.getString("right_side"));
                cmbFacing.setValue(rs.getString("facing"));
                cmbApprovedBy.setValue(rs.getString("approved_by"));
                txtPrice.setText(rs.getString("expected_price"));
                txtOtherInfo.setText(rs.getString("other_info"));

                String ptype=rs.getString("property_type");
                if("Commercial".equalsIgnoreCase(ptype)){
                    radCommercial.setSelected(true);
                }
                else if("Residential".equalsIgnoreCase(ptype)){
                    radResidential.setSelected(true);
                }
                else{
                    radAgricultural.setSelected(true);
                }

                String ctype=rs.getString("construction_type");
                if("Plot".equalsIgnoreCase(ctype)){
                    radPlot.setSelected(true);
                }else{
                    radConstructed.setSelected(true);
                }

                InputStream stream1=rs.getBinaryStream("pic1");
                if(stream1!=null){
                    imgPropertyPic1.setImage(new Image(stream1));
                    propertyPic1Placeholder.setVisible(false);
                }else{
                    imgPropertyPic1.setImage(null);
                    propertyPic1Placeholder.setVisible(true);
                }

                InputStream stream2=rs.getBinaryStream("pic2");
                if(stream2!=null){
                    imgPropertyPic2.setImage(new Image(stream2));
                    propertyPic2Placeholder.setVisible(false);
                }else{
                    imgPropertyPic2.setImage(null);
                    propertyPic2Placeholder.setVisible(true);
                }

                InputStream stream3=rs.getBinaryStream("pic3");
                if(stream3!=null){
                    imgPropertyPic3.setImage(new Image(stream3));
                    propertyPic3Placeholder.setVisible(false);
                }else{
                    imgPropertyPic3.setImage(null);
                    propertyPic3Placeholder.setVisible(true);
                }

                btnListNow.setDisable(true);
                txtMobile.setDisable(true);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
            showWarning("Unable to load property details.");
        }
    }

    void loadProperties(){
        cmbListedProperties.getItems().clear();
        try{
            String mob=txtMobile.getText().trim();
            PreparedStatement pst=con.prepareStatement(
                    "SELECT pid,area from property where mobile=?"
            );
            pst.setString(1,mob);
            ResultSet res=pst.executeQuery();
            boolean found=false;
            while(res.next()){
                found=true;
                int pid=res.getInt("pid");
                String area=res.getString("area");
                cmbListedProperties.getItems().add(pid+" - "+area);
            }
            if(found){
                cmbListedProperties.getSelectionModel().selectFirst();
                loadPropertiesDetails();
            }else{
                doClearProperty(null);
                txtMobile.setText(mob);
                showWarning("No property listed for this customer.");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
            showWarning("Unable to fetch properties.");
        }
    }

    @FXML
    void doFetch(ActionEvent event) {
        String mob=txtMobile.getText().trim();
        if(mob.length()!=10){
            showWarning("Enter a valid Mobile Number.");
            txtMobile.requestFocus();
            return;
        }
        try{
            PreparedStatement pst=con.prepareStatement(
                    "select name from customer where mobile=?"
            );
            pst.setString(1,mob);
            ResultSet res=pst.executeQuery();
            if(!res.next()){
                showWarning("Customer not found.\nPlease register customer first.");
                txtMobile.requestFocus();
                return;
            }
            loadProperties();
        }catch (SQLException e){
            System.out.println(e.getMessage());
            showWarning("Unable to fetch customer.");
        }
    }

    @FXML
    void doClearProperty(ActionEvent event) {
        txtMobile.clear();
        txtArea.clear();
        txtCity.clear();
        txtRight.clear();
        txtLeft.clear();
        txtFront.clear();
        txtRear.clear();
        txtPrice.clear();
        txtOtherInfo.clear();
        txtLocation.clear();
        txtSize.clear();
        cmbListedProperties.getItems().clear();
        cmbListedProperties.setValue(null);
        cmbFacing.getSelectionModel().clearSelection();
        cmbApprovedBy.getSelectionModel().clearSelection();
        radResidential.setSelected(true);
        radPlot.setSelected(true);
        btnListNow.setDisable(false);
        txtMobile.setDisable(false);
        pic1ref=null;
        pic2ref=null;
        pic3ref=null;
        imgPropertyPic1.setImage(null);
        imgPropertyPic2.setImage(null);
        imgPropertyPic3.setImage(null);
        propertyPic1Placeholder.setVisible(true);
        propertyPic2Placeholder.setVisible(true);
        propertyPic3Placeholder.setVisible(true);
        txtMobile.requestFocus();
    }

    boolean customerExists(String mob){
        try{
            PreparedStatement pst =con.prepareStatement("SELECT mobile FROM customer WHERE mobile=?");
            pst.setString(1,mob);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        }catch(SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @FXML
    void doListNow(ActionEvent event) {
        if(pic1ref == null) {
            showWarning("Please select the first property image.");
            return ;
        }
        if(!validate()){
            return;
        }
        try{
            String mobile = txtMobile.getText().trim();
            if(!customerExists(mobile)) {
                showWarning("Customer does not exist.\nPlease register customer first.");
                txtMobile.requestFocus();
                return;
            }

            String customerName;
            String customerEmail;
            PreparedStatement pstCustomer = con.prepareStatement("SELECT name,email FROM customer WHERE mobile=?");
            pstCustomer.setString(1, mobile);
            ResultSet rsCustomer = pstCustomer.executeQuery();
            if(rsCustomer.next()) {
                customerName = rsCustomer.getString("name");
                customerEmail = rsCustomer.getString("email");
            } else {
                customerName = "";
                customerEmail = "";
            }
            rsCustomer.close();
            pstCustomer.close();

            String location = txtLocation.getText().trim();
            String area = txtArea.getText().trim();
            String city = txtCity.getText().trim();
            String size = txtSize.getText().trim();
            String front = txtFront.getText().trim();
            String rear = txtRear.getText().trim();
            String left = txtLeft.getText().trim();
            String right = txtRight.getText().trim();
            String facing = cmbFacing.getValue();
            String approved = cmbApprovedBy.getValue();
            String price = txtPrice.getText().trim();
            String info = txtOtherInfo.getText().trim();
            String propertyType="";
            if (radCommercial.isSelected())
                propertyType = "Commercial";
            else if (radResidential.isSelected())
                propertyType = "Residential";
            else
                propertyType = "Agricultural";

            String constructionType = "";
            if (radPlot.isSelected())
                constructionType = "Plot";
            else
                constructionType = "Constructed";

            PreparedStatement pst = con.prepareStatement("INSERT INTO property " +
                            "(mobile,location,area,city,size,front_side,rear_side,left_side,right_side,facing,property_type,construction_type,approved_by,expected_price,other_info,pic1,pic2,pic3,registration_date) " +
                            "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,CURRENT_DATE)",Statement.RETURN_GENERATED_KEYS);
            pst.setString(1,mobile);
            pst.setString(2,location);
            pst.setString(3,area);
            pst.setString(4,city);
            pst.setBigDecimal(5, new BigDecimal(size));
            if(front.isBlank())
                pst.setNull(6, Types.DECIMAL);
            else
                pst.setBigDecimal(6, new BigDecimal(front));

            if(rear.isBlank())
                pst.setNull(7,Types.DECIMAL);
            else
                pst.setBigDecimal(7, new BigDecimal(rear));

            if(left.isBlank())
                pst.setNull(8, Types.DECIMAL);
            else
                pst.setBigDecimal(8, new BigDecimal(left));

            if(right.isBlank())
                pst.setNull(9,Types.DECIMAL);
            else
                pst.setBigDecimal(9, new BigDecimal(right));
            pst.setString(10,facing);
            pst.setString(11,propertyType);
            pst.setString(12,constructionType);
            pst.setString(13,approved);
            pst.setBigDecimal(14,new BigDecimal(price));
            pst.setString(15, info);

            FileInputStream stream1 = new FileInputStream(pic1ref);
            pst.setBinaryStream(16, stream1, (int) pic1ref.length());

            if(pic2ref != null) {
                FileInputStream stream2 = new FileInputStream(pic2ref);
                pst.setBinaryStream(17, stream2, (int) pic2ref.length());
            } else {
                pst.setNull(17, Types.BLOB);
            }
            if(pic3ref != null) {
                FileInputStream stream3 = new FileInputStream(pic3ref);
                pst.setBinaryStream(18, stream3, (int) pic3ref.length());
            }else{
                pst.setNull(18, Types.BLOB);
            }
            int rows=pst.executeUpdate();
            String propertyId;
            ResultSet rs=pst.getGeneratedKeys();
            if (rs.next()){
                propertyId = rs.getString(1);
            } else {
                propertyId = "";
            }
            rs.close();
            pst.close();
            if(rows>0){
                String finalCustomerEmail = customerEmail;
                String finalPropertyType = propertyType;
                String status = "Available";
                new Thread(() -> {
                    boolean sent = EmailService.sendPropertyAddedEmail(finalCustomerEmail,customerName,propertyId, finalPropertyType,city,location,size,facing,price,status);
                    Platform.runLater(() -> {
                        Stage stage = (Stage) txtMobile.getScene().getWindow();
                        if(sent){
                            Toast.success(stage,"Property Email Sent","Property listing confirmation email has been sent.");
                        } else {
                            Toast.error(stage,"Email Not Sent","Unable to send the property listing email.");
                        }
                    });
                }).start();
                showmsg("Property Listed Successfully.");
                doClearProperty(null);
            }else{
                showWarning("Unable to list property.");
            }
            pst.close();
        }catch (SQLException e){
            e.printStackTrace();
            showWarning("Unable to list property.");
        }catch (IOException | NumberFormatException e){
            e.printStackTrace();
            showWarning("Something went wrong.");
        }
    }

    @FXML
    void doRemoveListing(ActionEvent event) {
        if (cmbListedProperties.getValue() == null) {
            showWarning("Select a property first.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.initOwner(txtMobile.getScene().getWindow());
        confirm.setTitle("Confirm Removal");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to remove this property listing?");
        ButtonType result = confirm.showAndWait().orElse(ButtonType.CANCEL);

        if (result != ButtonType.OK) {
            return;
        }
        try{

            String mob=txtMobile.getText().trim();
            String selectedProperty=cmbListedProperties.getValue();
            int pid=Integer.parseInt(selectedProperty.split(" - ")[0]);
            String propertyId = String.valueOf(pid);
            String propertyType;
            String city;
            String location;
            String size;
            String customerName;
            String customerEmail = "";
            PreparedStatement pstInfo = con.prepareStatement(
                    "SELECT p.property_type,p.city,p.location,p.size,c.name,c.email FROM property p JOIN customer c ON p.mobile=c.mobile WHERE p.pid=?");

            pstInfo.setInt(1, pid);
            ResultSet rs = pstInfo.executeQuery();
            if(rs.next()){
                propertyType = rs.getString("property_type");
                city = rs.getString("city");
                location = rs.getString("location");
                size = rs.getString("size");
                customerName = rs.getString("name");
                customerEmail = rs.getString("email");
            } else {
                location = "";
                city = "";
                propertyType = "";
                customerName = "";
                size = "";
            }
            rs.close();
            pstInfo.close();
            final String finalCustomerEmail = customerEmail;
            PreparedStatement pst=con.prepareStatement("delete from property where pid=?");
            pst.setInt(1,pid);
            int rows=pst.executeUpdate();
            if(rows>0) {
                new Thread(() -> {
                    boolean sent = EmailService.sendPropertyDeletionEmail(
                            finalCustomerEmail,customerName,propertyId,propertyType,city,location,size
                    );

                    Platform.runLater(() -> {
                        Stage stage = (Stage) txtMobile.getScene().getWindow();

                        if(sent){
                            Toast.success(stage,
                                    "Property Email Sent",
                                    "Property deletion confirmation email has been sent.");
                        }else{
                            Toast.error(stage,
                                    "Email Not Sent",
                                    "Unable to send the property deletion email.");
                        }
                    });
                }).start();
                showmsg("Property Listing Removed Successfully.");
                doClearProperty(null);
                txtMobile.setText(mob);
                loadProperties();
            }else{
                showWarning("Property listing could not be removed.");
            }
        }catch (SQLException e) {
            System.out.println(e.getMessage());
            showWarning("Unable to remove property listing.");
        }catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            showWarning("Invalid property ID.");
        }
    }

    @FXML
    void doUpdateDetails(ActionEvent event) {

        if(cmbListedProperties.getValue() == null){
            showWarning("Select a property first.");
            return;
        }

        if(!validate()){
            return;
        }

        try {
            int pid =Integer.parseInt(cmbListedProperties.getValue().split(" - ")[0]);
            String sql = "update property set location=?, area=?, city=?, size=?, front_side=?, rear_side=?,left_side=?," +
                    "right_side=?, facing=?, property_type=?,construction_type=?, approved_by=?, expected_price=?, other_info=?";
            if(pic1ref!=null)
                sql+=", pic1=?";
            if(pic2ref!=null)
                sql+=", pic2=?";
            if(pic3ref!=null)
                sql+=", pic3=?";
            sql+= " where pid=?";

            PreparedStatement pst = con.prepareStatement(sql);
            int i = 1;
            pst.setString(i++, txtLocation.getText().trim());
            pst.setString(i++, txtArea.getText().trim());
            pst.setString(i++, txtCity.getText().trim());
            pst.setBigDecimal(i++, new BigDecimal(txtSize.getText().trim()));
            if (txtFront.getText().isBlank())
                pst.setNull(i++, Types.DECIMAL);
            else
                pst.setBigDecimal(i++, new BigDecimal(txtFront.getText().trim()));

            if (txtRear.getText().isBlank())
                pst.setNull(i++, Types.DECIMAL);
            else
                pst.setBigDecimal(i++, new BigDecimal(txtRear.getText().trim()));

            if (txtLeft.getText().isBlank())
                pst.setNull(i++, Types.DECIMAL);
            else
                pst.setBigDecimal(i++, new BigDecimal(txtLeft.getText().trim()));

            if (txtRight.getText().isBlank())
                pst.setNull(i++, Types.DECIMAL);
            else
                pst.setBigDecimal(i++, new BigDecimal(txtRight.getText().trim()));

            pst.setString(i++, cmbFacing.getValue());

            if (radCommercial.isSelected())
                pst.setString(i++, "Commercial");
            else if (radResidential.isSelected())
                pst.setString(i++, "Residential");
            else
                pst.setString(i++, "Agricultural");

            if (radPlot.isSelected())
                pst.setString(i++, "Plot");
            else
                pst.setString(i++, "Constructed");

            pst.setString(i++, cmbApprovedBy.getValue());
            pst.setBigDecimal(i++, new BigDecimal(txtPrice.getText().trim()));
            pst.setString(i++, txtOtherInfo.getText().trim());

            if(pic1ref!=null){
                FileInputStream stream = new FileInputStream(pic1ref);
                pst.setBinaryStream(i++, stream, (int) pic1ref.length());
            }

            if(pic2ref != null) {
                FileInputStream stream = new FileInputStream(pic2ref);
                pst.setBinaryStream(i++, stream, (int) pic2ref.length());
            }

            if(pic3ref != null) {
                FileInputStream stream = new FileInputStream(pic3ref);
                pst.setBinaryStream(i++, stream, (int) pic3ref.length());
            }

            pst.setInt(i, pid);

            int rows=pst.executeUpdate();
            String propertyId = String.valueOf(pid);
            String location = txtLocation.getText().trim();
            String city = txtCity.getText().trim();
            String size = txtSize.getText().trim();
            String facing = cmbFacing.getValue();
            String price = txtPrice.getText().trim();
            String status = "Available";
            String propertyType;
            if (radCommercial.isSelected())
                propertyType = "Commercial";
            else if (radResidential.isSelected())
                propertyType = "Residential";
            else
                propertyType = "Agricultural";

            final String finalPropertyType = propertyType;
            String customerName = "";
            String customerEmail = "";
            PreparedStatement pstCustomer = con.prepareStatement("SELECT name,email FROM customer WHERE mobile=?");
            pstCustomer.setString(1, txtMobile.getText().trim());
            ResultSet rs = pstCustomer.executeQuery();
            if (rs.next()) {
                customerName = rs.getString("name");
                customerEmail = rs.getString("email");
            }
            rs.close();
            pstCustomer.close();
            final String finalcustomerName = customerName;
            final String finalCustomerEmail = customerEmail;
            if (rows > 0) {
                new Thread(() -> {
                    boolean sent = EmailService.sendPropertyUpdatedEmail(finalCustomerEmail, finalcustomerName, propertyId,
                            finalPropertyType, city, location, size, facing, price, status);
                    Platform.runLater(() -> {
                        Stage stage = (Stage) txtMobile.getScene().getWindow();
                        if(sent){
                            Toast.success(stage,"Property Update Email Sent","Property update confirmation email has been sent.");
                        }else{
                            Toast.error(stage,"Email Not Sent","Unable to send the property update email.");
                        }
                    });
                }).start();
                showmsg("Property Details Updated Successfully.");
                loadProperties();
            } else {
                showWarning("Property not found.");
            }
            pst.close();
        }
        catch (SQLIntegrityConstraintViolationException e) {
            e.printStackTrace();
            showWarning("Duplicate data found.");
        }
        catch (Exception e) {
            e.printStackTrace();
            showWarning("Unable to update property.");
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
        txtMobile.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,10}")) {
                return change;
            }
            return null;
        }));
        txtSize.setTextFormatter(new TextFormatter<>(change ->{
            if(change.getControlNewText().matches("\\d{0,8}(\\.\\d{0,2})?")){
                return change;
            }
            return null;
        } ));
        txtFront.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,8}(\\.\\d{0,2})?")) {
                return change;
            }
            return null;
        }));
        txtRear.setTextFormatter(new TextFormatter<>(change ->{
            if(change.getControlNewText().matches("\\d{0,8}(\\.\\d{0,2})?")){
                return change;
            }
            return null;
        } ));
        txtLeft.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,8}(\\.\\d{0,2})?")) {
                return change;
            }
            return null;
        }));
        txtRight.setTextFormatter(new TextFormatter<>(change ->{
            if(change.getControlNewText().matches("\\d{0,8}(\\.\\d{0,2})?")){
                return change;
            }
            return null;
        } ));
        txtPrice.setTextFormatter(new TextFormatter<>(change -> {
            if(change.getControlNewText().matches("\\d{0,13}(\\.\\d{0,2})?"))
                return change;
            return null;
        }));
    }

    @FXML
    void initialize() {
        doconnect();
        doformat();
        cmbFacing.getItems().addAll("North","South","East","West","North-East","North-West","South-East","South-West");
        cmbApprovedBy.getItems().addAll("GMADA","PUDA","MC","HUDA","Improvement Trust","Village Panchayat","Other");
        cmbListedProperties.setOnAction(event -> {
            loadPropertiesDetails();
        });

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
