package Controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import BeanClasses.PropertyBean;
import Util.Database_Connection;
import Util.SceneSwitcher;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PropertyViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnClearFilters;

    @FXML
    private Button btnExportExcel;

    @FXML
    private Button btnGeneratePdf;

    @FXML
    private Button btnShowProperties;

    @FXML
    private ComboBox<String> cmbArea;

    @FXML
    private ComboBox<String> cmbCity;

    @FXML
    private ComboBox<String> cmbConstructionType;

    @FXML
    private ComboBox<String> cmbPropertyType;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TableView<PropertyBean> tblProperties;

    @FXML
    private TextField txtMaxRange;

    @FXML
    private TextField txtMinRange;

    @FXML
    void doBack(ActionEvent event) {
        SceneSwitcher.switchScene(
                "/view/Dashboard.fxml",
                "EstateFlow - Dashboard",
                event
        );
    }

    @FXML
    void doClearFilters(ActionEvent event) {
        cmbPropertyType.getSelectionModel().selectFirst();
        cmbConstructionType.getSelectionModel().selectFirst();
        cmbCity.getSelectionModel().selectFirst();
        cmbArea.getItems().clear();
        cmbArea.getItems().add("Any");
        cmbArea.getSelectionModel().selectFirst();
        cmbStatus.getSelectionModel().selectFirst();
        txtMinRange.clear();
        txtMaxRange.clear();
        tblProperties.getItems().clear();
        doShowProperties(null);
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
            Sheet sheet=workbook.createSheet("Properties");
            Row header=sheet.createRow(0);

            for(int i=0;i<tblProperties.getColumns().size()-1;i++){
                Cell cell=header.createCell(i);
                cell.setCellValue(tblProperties.getColumns().get(i).getText());
            }

            for(int i=0;i<tblProperties.getItems().size();i++){
                Row row=sheet.createRow(i+1);
                PropertyBean obj=tblProperties.getItems().get(i);

                row.createCell(0).setCellValue(obj.getPid());
                row.createCell(1).setCellValue(obj.getName());
                row.createCell(2).setCellValue(obj.getMobile());
                row.createCell(3).setCellValue(obj.getLocation());
                row.createCell(4).setCellValue(obj.getArea());
                row.createCell(5).setCellValue(obj.getCity());
                row.createCell(6).setCellValue(obj.getSize());
                row.createCell(7).setCellValue(obj.getFacing());
                row.createCell(8).setCellValue(obj.getPropertyType());
                row.createCell(9).setCellValue(obj.getConstructionType());
                row.createCell(10).setCellValue(obj.getApprovedBy());
                row.createCell(11).setCellValue(obj.getExpectedPrice());
                row.createCell(12).setCellValue(obj.getStatus());
            }

            for(int i=0;i<tblProperties.getColumns().size()-1;i++){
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
    void doGeneratePdf(ActionEvent event) {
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
            Paragraph title=new Paragraph("EstateFlow - Property Report",titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(100);
            infoTable.setWidths(new float[]{1, 1});
            PdfPCell leftCell=new PdfPCell(new Phrase("Total Properties : " + tblProperties.getItems().size()));
            leftCell.setBorder(Rectangle.NO_BORDER);
            leftCell.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell rightCell=new PdfPCell(new Phrase("Generated on : " + now.format(dtf)));
            rightCell.setBorder(Rectangle.NO_BORDER);
            rightCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            infoTable.addCell(leftCell);
            infoTable.addCell(rightCell);
            document.add(infoTable);
            Paragraph space = new Paragraph();
            space.setSpacingAfter(10);
            document.add(space);

            PdfPTable table=new PdfPTable(9);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{
                    1.2f,   // Property ID
                    2.3f,   // Owner
                    2.0f,   // Mobile
                    3.2f,   // Location
                    2.0f,   // City
                    1.5f,   // Size
                    2.2f,   // Property Type
                    2.4f,   // Expected Price
                    1.8f,   // Status
            });
            Font headerFont=new Font(Font.HELVETICA,10,Font.BOLD);
            String[] headers = {
                    "Prop.\nID",
                    "Owner",
                    "Mobile",
                    "Location",
                    "City",
                    "Size\n(Sq yd)",
                    "Property\nType",
                    "Expected\nPrice",
                    "Status"
            };
            for(String h:headers){
                PdfPCell headerCell = new PdfPCell(new Phrase(h, headerFont));
                headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                headerCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                headerCell.setPadding(8);
                headerCell.setFixedHeight(45);
                table.addCell(headerCell);
            }

            Font bodyFont = new Font(Font.HELVETICA, 9);
            for(PropertyBean obj:tblProperties.getItems()){
                table.addCell(new Phrase(obj.getPid(), bodyFont));
                table.addCell(new Phrase(obj.getName(), bodyFont));
                table.addCell(new Phrase(obj.getMobile(), bodyFont));
                table.addCell(new Phrase(obj.getLocation(), bodyFont));
                table.addCell(new Phrase(obj.getCity(), bodyFont));
                table.addCell(new Phrase(obj.getSize(), bodyFont));
                table.addCell(new Phrase(obj.getPropertyType(), bodyFont));
                table.addCell(new Phrase(obj.getExpectedPrice(), bodyFont));
                table.addCell(new Phrase(obj.getStatus(), bodyFont));
            }
            document.add(table);
            document.close();
            showmsg("PDF Exported Successfully.");
        }catch (Exception e){
            e.printStackTrace();
            showWarning("Unable to export PDF.\nPlease try again.");
        }
    }

    @FXML
    void doShowProperties(ActionEvent event) {
        tblProperties.getItems().clear();
        StringBuilder query=new StringBuilder("Select p.pid,c.name,p.mobile,p.location,p.area,p.city,p.size,p.facing,p.property_type," +
                "p.construction_type,p.approved_by,p.expected_price,p.status,p.pic1 from property p join customer c " +
                "on p.mobile=c.mobile where 1=1");
        try{
            if(!cmbPropertyType.getValue().equals("Any")) {
                query.append(" AND p.property_type=?");
            }

            if(!cmbConstructionType.getValue().equals("Any")) {
                query.append(" AND p.construction_type=?");
            }

            if(!cmbCity.getValue().equals("Any")) {
                query.append(" AND p.city=?");
            }

            if(cmbArea.getValue()!= null && !cmbArea.getValue().equals("Any")) {
                query.append(" AND p.area=?");
            }

            if(!cmbStatus.getValue().equals("Any")) {
                query.append(" AND p.status=?");
            }

            if(!txtMinRange.getText().isBlank()) {
                query.append(" AND p.expected_price>=?");
            }

            if(!txtMaxRange.getText().isBlank()) {
                query.append(" AND p.expected_price<=?");
            }
            query.append(" ORDER BY p.pid DESC");

            PreparedStatement pst=con.prepareStatement(query.toString());
            int index=1;
            if(!cmbPropertyType.getValue().equals("Any")){
                pst.setString(index++,cmbPropertyType.getValue());
            }

            if(!cmbConstructionType.getValue().equals("Any")) {
                pst.setString(index++,cmbConstructionType.getValue());
            }

            if(!cmbCity.getValue().equals("Any")) {
                pst.setString(index++,cmbCity.getValue());
            }

            if(cmbArea.getValue()!=null && !cmbArea.getValue().equals("Any")) {
                pst.setString(index++,cmbArea.getValue());
            }

            if(!cmbStatus.getValue().equals("Any")){
                pst.setString(index++,cmbStatus.getValue());
            }

            if(!txtMinRange.getText().isBlank()){
                pst.setDouble(index++,Double.parseDouble(txtMinRange.getText()));
            }

            if(!txtMaxRange.getText().isBlank()){
                pst.setDouble(index++,Double.parseDouble(txtMaxRange.getText()));
            }

            ResultSet rs = pst.executeQuery();
            while (rs.next()){
                InputStream stream=rs.getBinaryStream("pic1");
                Image img=null;
                if(stream!=null){
                    img=new Image(stream);
                }
                PropertyBean obj=new PropertyBean(
                        rs.getString("pid"),rs.getString("name"),rs.getString("mobile"),
                        rs.getString("location"),rs.getString("area"),rs.getString("city"),
                        rs.getString("size"), rs.getString("facing"),rs.getString("property_type"),
                        rs.getString("construction_type"),rs.getString("approved_by"),
                        rs.getString("expected_price"),rs.getString("status"),img
                );
                tblProperties.getItems().add(obj);
            }
            if(tblProperties.getItems().isEmpty()) {
                showWarning("No Property Found.");
            }
        }catch(Exception e) {
            e.printStackTrace();
        }

    }

    @FXML
    void showArea(ActionEvent event) {
        cmbArea.getItems().clear();
        cmbArea.getItems().add("Any");
        String city=cmbCity.getValue();
        if(city==null || city.equals("Any")) {
            cmbArea.getSelectionModel().selectFirst();
            return;
        }
        try{
            PreparedStatement pst=con.prepareStatement("SELECT distinct area from property where city=? order by area");
            pst.setString(1,city);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                cmbArea.getItems().add(res.getString("area"));
                }
            cmbArea.getSelectionModel().selectFirst();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        doConnect();
        doFormat();
        loadFilters();
        cmbArea.getItems().add("Any");
        cmbArea.getSelectionModel().selectFirst();
        createCol();
        doShowProperties(null);
    }

    void createCol(){
        TableColumn<PropertyBean,String> pidcol=new TableColumn<PropertyBean,String>("Property Id");
        pidcol.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("pid"));

        TableColumn<PropertyBean,String> namecol=new TableColumn<PropertyBean,String>("Owner");
        namecol.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("name"));

        TableColumn<PropertyBean,String> mobcol=new TableColumn<PropertyBean,String>("Mobile");
        mobcol.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("mobile"));

        TableColumn<PropertyBean,String> loc=new TableColumn<PropertyBean,String>("Location");
        loc.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("location"));

        TableColumn<PropertyBean,String> area=new TableColumn<PropertyBean,String>("Area");
        area.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("area"));

        TableColumn<PropertyBean,String> city=new TableColumn<PropertyBean,String>("City");
        city.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("city"));

        TableColumn<PropertyBean,String> size=new TableColumn<PropertyBean,String>("Size");
        size.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("size"));

        TableColumn<PropertyBean,String> facing=new TableColumn<PropertyBean,String>("Facing");
        facing.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("facing"));

        TableColumn<PropertyBean,String> ptype=new TableColumn<PropertyBean,String>("Property Type");
        ptype.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("propertyType"));

        TableColumn<PropertyBean,String> ctype=new TableColumn<PropertyBean,String>("Construction");
        ctype.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("constructionType"));

        TableColumn<PropertyBean,String> approved=new TableColumn<PropertyBean,String>("Approved By");
        approved.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("approvedBy"));

        TableColumn<PropertyBean,String> price=new TableColumn<PropertyBean,String>("Expected Price");
        formatCurrencyColumn(price);
        price.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("expectedPrice"));

        TableColumn<PropertyBean,String> status=new TableColumn<PropertyBean,String>("Status");
        status.setCellValueFactory(new PropertyValueFactory<PropertyBean,String>("status"));

        TableColumn<PropertyBean, ImageView> pcol=new TableColumn<>("Picture");
        pcol.setCellValueFactory(cellData ->{
            ImageView imgv=new ImageView(cellData.getValue().getPic1());
            imgv.setFitWidth(90);
            imgv.setFitHeight(70);
            imgv.setPreserveRatio(true);
            imgv.setSmooth(true);

            return new ReadOnlyObjectWrapper<>(imgv);
        });
        pcol.setPrefWidth(140);
        pcol.setStyle("-fx-alignment:CENTER;");

        tblProperties.getColumns().addAll(pidcol,namecol,mobcol,loc,area,city,size,facing,ptype,ctype,approved,price,status,pcol);
        tblProperties.setFixedCellSize(90);
        tblProperties.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    void loadFilters(){
        loadCombo(cmbPropertyType,"property_type");
        loadCombo(cmbConstructionType,"construction_type");
        loadCombo(cmbCity,"city");
        cmbStatus.getItems().addAll("Any","Available","Under Deal","Sold");
        cmbStatus.getSelectionModel().selectFirst();
    }

    void loadCombo(ComboBox<String>combo,String column){
        combo.getItems().clear();
        combo.getItems().add("Any");
        try{
            PreparedStatement pst=con.prepareStatement("SELECT distinct "+column+" from property order by "+column);
            ResultSet res=pst.executeQuery();
            while(res.next()){
                String value=res.getString(1);
                if(value!=null && !value.isBlank()){
                    combo.getItems().add(value);
                }
            }
            combo.getSelectionModel().selectFirst();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void doFormat(){
        txtMaxRange.setTextFormatter(new TextFormatter<>(change -> {
            if(change.getControlNewText().matches("\\d{0,15}(\\.\\d{0,2})?")){
                return change;
            }
            return null;
        }));

        txtMinRange.setTextFormatter(new TextFormatter<>(change -> {
            if(change.getControlNewText().matches("\\d{0,15}(\\.\\d{0,2})?")){
                return change;
            }
            return null;
        }));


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
        alert.initOwner(txtMaxRange.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    void showmsg(String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(txtMaxRange.getScene().getWindow());
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void formatCurrencyColumn(TableColumn<PropertyBean, String> column) {

        column.setCellFactory(col -> new TableCell<>() {

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null || item.isBlank()) {
                    setText(null);
                } else {
                    try {
                        long amount = Long.parseLong(item);
                        setText("₹ " + String.format("%,d", amount));
                    } catch (NumberFormatException e) {
                        setText(item);
                    }
                }
            }
        });
    }
}
