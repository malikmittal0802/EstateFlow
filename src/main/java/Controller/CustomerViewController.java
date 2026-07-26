package Controller;

import java.io.*;
import java.net.URL;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

import Util.Database_Connection;
import Util.SceneSwitcher;
import com.lowagie.text.Font;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import BeanClasses.CustomerBean;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.image.Image;
import javafx.scene.image.Image.*;
import javafx.scene.image.ImageView;




public class CustomerViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnExcel;

    @FXML
    private Button btnPdf;

    @FXML
    private Button btnShow;

    @FXML
    private ComboBox<String> cmbCustomerType;

    @FXML
    private TableView<CustomerBean> tblCustomers;

    @FXML
    private Button btnBack;

    @FXML
    void doBack(ActionEvent event) {
        SceneSwitcher.switchScene(
                "/view/Dashboard.fxml",
                "EstateFlow - Dashboard",
                event
        );
    }

    @FXML
    void doExportExcel(ActionEvent event) {
        try{
            FileChooser chooser=new FileChooser();
            chooser.setTitle("Save Excel File");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files","*.xlsx"));
            File file=chooser.showSaveDialog(null);
            if(file==null)
                return;

            Workbook workbook=new XSSFWorkbook();
            Sheet sheet=workbook.createSheet("Customers");
            Row header=sheet.createRow(0);

            for(int i=0;i<tblCustomers.getColumns().size()-1;i++){
                Cell cell=header.createCell(i);
                cell.setCellValue(tblCustomers.getColumns().get(i).getText());
            }

            for(int i=0;i<tblCustomers.getItems().size();i++){
                Row row=sheet.createRow(i+1);
                CustomerBean obj=tblCustomers.getItems().get(i);

                row.createCell(0).setCellValue(obj.getName());
                row.createCell(1).setCellValue(obj.getMobile());
                row.createCell(2).setCellValue(obj.getType());
                row.createCell(3).setCellValue(obj.getEmail());
                row.createCell(4).setCellValue(obj.getAddress());
                row.createCell(5).setCellValue(obj.getCity());
            }

            for(int i=0;i<tblCustomers.getColumns().size()-1;i++){
                sheet.autoSizeColumn(i);
            }

            FileOutputStream fos=new FileOutputStream(file);
            workbook.write(fos);
            fos.close();
            workbook.close();
            showmsg("Excel Exported");
        }catch(Exception e){
            e.printStackTrace();
            showWarning("Unable to export excel.\nPlease try again...");
        }
    }

    @FXML
    void doExportPdf(ActionEvent event) {
        try{
            FileChooser chooser=new FileChooser();
            chooser.setTitle("Save Pdf");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Pdf Files","*.pdf"));
            File file=chooser.showSaveDialog(null);
            if(file==null)
                return;

            Document document=new Document(PageSize.A4.rotate());
            PdfWriter.getInstance(document,new FileOutputStream(file));
            document.open();

            Font titleFont=new Font(Font.HELVETICA,18, Font.BOLD);
            Paragraph title=new Paragraph("EstateFlow - Customer Report",titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setWidths(new float[]{1, 1});
            PdfPCell leftCell=new PdfPCell(new Phrase("Total Customers : " + tblCustomers.getItems().size()));
            leftCell.setBorder(Rectangle.NO_BORDER);
            leftCell.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell rightCell=new PdfPCell(new Phrase("Generated on : " + now.format(dtf)));
            rightCell.setBorder(Rectangle.NO_BORDER);
            rightCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            infoTable.addCell(leftCell);
            infoTable.addCell(rightCell);
            document.add(infoTable);
            document.add(new Paragraph("\n"));

            PdfPTable table=new PdfPTable(tblCustomers.getColumns().size()-1);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{2.4f,2.4f,1.6f,3.7f,3.2f,2.0f});

            Font headerFont=new Font(Font.HELVETICA,12,Font.BOLD);
            String[] headers={"Name","Mobile","Type","Email","Address","City"};
            for(String h:headers){
                PdfPCell headerCell=new PdfPCell(new Phrase(h, headerFont));
//                headerCell.setBackgroundColor(new Color(35, 43, 54));
                headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                headerCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                headerCell.setPadding(8);
                table.addCell(headerCell);
            }


            for(CustomerBean obj:tblCustomers.getItems()){
                table.addCell(obj.getName());
                table.addCell(obj.getMobile());
                table.addCell(obj.getType());
                table.addCell(obj.getEmail());
                table.addCell(obj.getAddress());
                table.addCell(obj.getCity());
            }
            document.add(table);
            document.close();
            showmsg("PDF Exported Successfully.");
        }catch (Exception e){
            e.printStackTrace();
            showWarning("Unable to export PDF.\nPlease try again.");
        }

    }

    ObservableList<CustomerBean> getAllRecords(){
        ObservableList<CustomerBean> list= FXCollections.observableArrayList();
        try {
            PreparedStatement pst = con.prepareStatement("select * from customer");
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                String name = res.getString("name");
                String mobile = res.getString("mobile");
                String type = res.getString("ctype");
                String email = res.getString("email");
                String address = res.getString("address");
                String city = res.getString("city");
                InputStream stream=res.getBinaryStream("pic");
                Image img=null;
                if(stream!=null){
                    img=new Image(stream);
                }
                CustomerBean obj = new CustomerBean(name, mobile, type, email, address, city, img);
                list.add(obj);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    ObservableList<CustomerBean> getRecordsByType(String type){
        ObservableList<CustomerBean> list= FXCollections.observableArrayList();
        try {
            PreparedStatement pst = con.prepareStatement("select * from customer where ctype=?");
            pst.setString(1,type);
            ResultSet res = pst.executeQuery();
            while (res.next()) {
                String name = res.getString("name");
                String mobile = res.getString("mobile");
                String ctype = res.getString("ctype");
                String email = res.getString("email");
                String address = res.getString("address");
                String city = res.getString("city");
                InputStream stream=res.getBinaryStream("pic");
                Image img=null;
                if(stream!=null){
                    img=new Image(stream);
                }
                CustomerBean obj = new CustomerBean(name, mobile, ctype, email, address, city,img);
                list.add(obj);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    void createCol(){
        TableColumn<CustomerBean,String> namecol=new TableColumn<CustomerBean,String>("Name");
        namecol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("name"));

        TableColumn<CustomerBean,String> mobcol=new TableColumn<CustomerBean,String>("Mobile");
        mobcol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("mobile"));

        TableColumn<CustomerBean,String> tcol=new TableColumn<CustomerBean,String>("Type");
        tcol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("type"));

        TableColumn<CustomerBean,String> ecol=new TableColumn<CustomerBean,String>("Email Id");
        ecol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("email"));

        TableColumn<CustomerBean,String> acol=new TableColumn<CustomerBean,String>("Address");
        acol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("address"));

        TableColumn<CustomerBean,String> citycol=new TableColumn<CustomerBean,String>("City");
        citycol.setCellValueFactory(new PropertyValueFactory<CustomerBean,String>("city"));

        TableColumn<CustomerBean, ImageView> pcol=new TableColumn<>("Profile Pic");
        pcol.setCellValueFactory(cellData ->{
            ImageView img = new ImageView(cellData.getValue().getPic());
            img.setFitWidth(95);
            img.setFitHeight(95);
            img.setPreserveRatio(true);
            img.setSmooth(true);

            return new ReadOnlyObjectWrapper<>(img);
        });
        pcol.setPrefWidth(140);
        pcol.setStyle("-fx-alignment:CENTER;");

        tblCustomers.getColumns().addAll(namecol,mobcol,tcol,ecol,acol,citycol,pcol);
    }

    @FXML
    void doShow(ActionEvent event) {
        String type=cmbCustomerType.getSelectionModel().getSelectedItem();
        if(type.equalsIgnoreCase("All Customers")){
            tblCustomers.setItems(getAllRecords());
        }
        else{
            tblCustomers.setItems(getRecordsByType(type));
        }
    }

    @FXML
    void initialize() {
       cmbCustomerType.getItems().addAll("All Customers","Buyer","Seller","Both");
       cmbCustomerType.getSelectionModel().selectFirst();
       doConnect();
       createCol();
       tblCustomers.setFixedCellSize(100);
       tblCustomers.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
       doShow(null);
    }

    Connection con;
    void doConnect(){
        con= Database_Connection.doConnectToDb();
        if(con==null)
            System.out.println("Connection Error");
        else
            System.out.println("Database Connected Successfully...");
    }

    void showWarning(String msg){
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.initOwner(cmbCustomerType.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    void showmsg(String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(cmbCustomerType.getScene().getWindow());
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

}
