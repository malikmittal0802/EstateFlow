package Controller;

import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import BeanClasses.DealsBean;
import Util.Database_Connection;
import Util.SceneSwitcher;
import com.lowagie.text.PageSize;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class DealsViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnClearFilters;

    @FXML
    private Button btnExportExcel;

    @FXML
    private Button btnExportPdf;

    @FXML
    private Button btnSearchDeals;

    @FXML
    private ComboBox<String> cmbSearchBy;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private DatePicker dpDateFrom;

    @FXML
    private DatePicker dpDateTo;

    @FXML
    private Label lblTotalCommission;

    @FXML
    private Label lblTotalDeals;

    @FXML
    private Label lblTotalFinalAmount;

    @FXML
    private TableView<DealsBean> tblDeals;

    @FXML
    private TextField txtSearchValue;


    @FXML
    void doBack(ActionEvent event) {
        SceneSwitcher.switchScene(
                "/view/Dashboard.fxml",
                "EstateFlow - Dashboard",
                event
        );
    }

    @FXML
    void changePlaceholder(ActionEvent event) {
        String option=cmbSearchBy.getValue();
        TextFormatter<String> formatter = null;
        switch(option){
            case "Property ID":
                txtSearchValue.setPromptText("Enter Property ID");
                formatter = new TextFormatter<>(change ->
                        change.getControlNewText().matches("\\d*") ? change : null);
                break;

            case "Buyer Mobile":
                txtSearchValue.setPromptText("Enter Buyer Mobile");
                formatter = new TextFormatter<>(change ->
                        change.getControlNewText().matches("\\d{0,10}") ? change : null);
                break;

            case "Seller Mobile":
                txtSearchValue.setPromptText("Enter Seller Mobile");
                formatter=new TextFormatter<>(change ->
                        change.getControlNewText().matches("\\d{0,10}")?change:null);
                break;
        }
        txtSearchValue.clear();
        txtSearchValue.setTextFormatter(null);
        txtSearchValue.setTextFormatter(formatter);
    }

    @FXML
    void doClearFilters(ActionEvent event) {
        cmbSearchBy.getSelectionModel().selectFirst();
        txtSearchValue.clear();
        cmbStatus.getSelectionModel().selectFirst();
        dpDateFrom.setValue(null);
        dpDateTo.setValue(null);
        changePlaceholder(null);
        loadAllDeals();
    }

    ObservableList<DealsBean> dealList = FXCollections.observableArrayList();
    void loadAllDeals(){
        dealList.clear();
        long totalAmount = 0;
        long totalCommission = 0;
        try{
            PreparedStatement pst=con.prepareStatement("SELECT * from deals order by deal_id desc ");
            ResultSet rs = pst.executeQuery();
            while(rs.next()) {
                String rdate=rs.getString("registry_date");
                if(rdate==null || rdate.isBlank()){
                    rdate="Registry Pending";
                }
                dealList.add(new DealsBean(
                        rs.getString("deal_id"),
                        rs.getString("pid"),
                        rs.getString("seller_name"),
                        rs.getString("seller_mobile"),
                        rs.getString("buyer_name"),
                        rs.getString("buyer_mobile"),
                        rs.getString("final_amount"),
                        rs.getString("deal_date"),
                        rdate,
                        rs.getString("total_commission"),
                        rs.getString("status")
                ));
                totalAmount+=rs.getLong("final_amount");
                totalCommission+=rs.getLong("total_commission");
            }
            tblDeals.setItems(dealList);
            lblTotalDeals.setText(String.valueOf(dealList.size()));
            lblTotalFinalAmount.setText("₹ "+String.format("%,d",totalAmount));
            lblTotalCommission.setText("₹ "+String.format("%,d",totalCommission));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void doExportExcel(ActionEvent event) {
        if (dealList.isEmpty()) {
            showWarning("No data to export.");
            return;
        }
        try{
            FileChooser chooser=new FileChooser();
            chooser.setTitle("Save Excel File");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files","*.xlsx"));
            File file=chooser.showSaveDialog(null);
            if(file==null)
                return;

            Workbook workbook=new XSSFWorkbook();
            Sheet sheet=workbook.createSheet("Deals");
            Row header=sheet.createRow(0);

            for(int i=0;i<tblDeals.getColumns().size();i++){
                Cell cell=header.createCell(i);
                cell.setCellValue(tblDeals.getColumns().get(i).getText());
            }

            for(int i=0;i<tblDeals.getItems().size();i++){
                Row r=sheet.createRow(i+1);
                DealsBean d=tblDeals.getItems().get(i);

                r.createCell(0).setCellValue(d.getDid());
                r.createCell(1).setCellValue(d.getPid());
                r.createCell(2).setCellValue(d.getSname());
                r.createCell(3).setCellValue(d.getSmob());
                r.createCell(4).setCellValue(d.getBname());
                r.createCell(5).setCellValue(d.getBmob());
                r.createCell(6).setCellValue(d.getFamt());
                r.createCell(7).setCellValue(d.getDealDate());
                r.createCell(8).setCellValue(d.getRegistryDate());
                r.createCell(9).setCellValue(d.getCommission());
                r.createCell(10).setCellValue(d.getStatus());
            }

            for(int i=0;i<tblDeals.getColumns().size()-1;i++){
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

        if (dealList.isEmpty()) {
            showWarning("No data to export.");
            return;
        }

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save PDF");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
        );
        chooser.setInitialFileName("Deals.pdf");

        File file = chooser.showSaveDialog(tblDeals.getScene().getWindow());

        if (file == null)
            return;

        try {

            Document document = new Document(PageSize.A4.rotate());

            PdfWriter.getInstance(document, new FileOutputStream(file));

            document.open();

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);

            Paragraph title = new Paragraph("Deals Report", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(15);

            document.add(title);

            PdfPTable table = new PdfPTable(11);
            table.setWidthPercentage(100);

            table.setWidths(new float[]{
                    1.1f,
                    1.3f,
                    1.9f,
                    2.0f,
                    1.9f,
                    2.0f,
                    2.0f,
                    1.8f,
                    1.8f,
                    1.8f,
                    1.3f
            });

            Font headFont = new Font(Font.HELVETICA,10,Font.BOLD);

            String[] headers = {
                    "Deal ID",
                    "Property ID",
                    "Seller",
                    "Seller Mobile",
                    "Buyer",
                    "Buyer Mobile",
                    "Final Amount",
                    "Deal Date",
                    "Registry Date",
                    "Commission",
                    "Status"
            };

            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, headFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            Font body = new Font(Font.HELVETICA,9);

            for (DealsBean d : dealList) {

                table.addCell(new Phrase(d.getDid(), body));
                table.addCell(new Phrase(d.getPid(), body));
                table.addCell(new Phrase(d.getSname(), body));
                table.addCell(new Phrase(d.getSmob(), body));
                table.addCell(new Phrase(d.getBname(), body));
                table.addCell(new Phrase(d.getBmob(), body));
                table.addCell(new Phrase(d.getFamt(), body));
                table.addCell(new Phrase(d.getDealDate(), body));
                table.addCell(new Phrase(d.getRegistryDate(), body));
                table.addCell(new Phrase(d.getCommission(), body));
                table.addCell(new Phrase(d.getStatus(), body));
            }

            document.add(table);
            document.close();

            showmsg("PDF exported successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            showWarning("Export failed.");
        }
    }

    @FXML
    void doSearchDeals(ActionEvent event) {
        if(dpDateFrom.getValue() != null && dpDateTo.getValue() != null && dpDateFrom.getValue().isAfter(dpDateTo.getValue())) {
            showWarning("From Date cannot be later than To Date.");
            dpDateFrom.setValue(null);
            dpDateTo.setValue(null);
            dpDateFrom.requestFocus();
            return;
        }
        dealList.clear();
        long totalAmount = 0;
        long totalCommission = 0;
        try{
            StringBuilder query=new StringBuilder("SELECT * FROM deals WHERE 1=1");
            ArrayList<Object> params = new ArrayList<>();
            if (!txtSearchValue.getText().trim().isEmpty()) {
                switch (cmbSearchBy.getValue()) {
                    case "Property ID":
                        query.append(" and pid=?");
                        params.add(Integer.parseInt(txtSearchValue.getText().trim()));
                        break;

                    case "Buyer Mobile":
                        query.append(" AND buyer_mobile=?");
                        params.add(txtSearchValue.getText().trim());
                        break;

                    case "Seller Mobile":
                        query.append(" AND seller_mobile=?");
                        params.add(txtSearchValue.getText().trim());
                        break;
                }
            }
            if (!cmbStatus.getValue().equals("All")) {
                query.append(" AND status=?");
                params.add(cmbStatus.getValue());
            }

            if (dpDateFrom.getValue() != null) {
                query.append(" AND deal_date>=?");
                params.add(java.sql.Date.valueOf(dpDateFrom.getValue()));
            }

            if (dpDateTo.getValue() != null) {
                query.append(" AND deal_date<=?");
                params.add(java.sql.Date.valueOf(dpDateTo.getValue()));
            }
            query.append(" ORDER BY deal_id DESC");

            PreparedStatement pst=con.prepareStatement(query.toString());
            for(int i=0;i<params.size();i++){
                pst.setObject(i+1,params.get(i));
            }
            ResultSet rs = pst.executeQuery();
            while(rs.next()) {
                String rdate=rs.getString("registry_date");
                if(rdate==null || rdate.isBlank()){
                    rdate="Registry Pending";
                }
                dealList.add(new DealsBean(
                        rs.getString("deal_id"),
                        rs.getString("pid"),
                        rs.getString("seller_name"),
                        rs.getString("seller_mobile"),
                        rs.getString("buyer_name"),
                        rs.getString("buyer_mobile"),
                        rs.getString("final_amount"),
                        rs.getString("deal_date"),
                        rdate,
                        rs.getString("total_commission"),
                        rs.getString("status")
                ));
                totalAmount += rs.getLong("final_amount");
                totalCommission += rs.getLong("total_commission");
            }
            if (dealList.isEmpty()) {
                showWarning("No matching deals found.");
            }
            tblDeals.setItems(dealList);

            lblTotalDeals.setText(String.valueOf(dealList.size()));
            lblTotalFinalAmount.setText("₹ " + String.format("%,d", totalAmount));
            lblTotalCommission.setText("₹ " + String.format("%,d", totalCommission));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void initialize() {
        dpDateTo.setEditable(false);
        dpDateFrom.setEditable(false);
        tblDeals.getColumns().clear();
        doConnect();
        cmbSearchBy.getItems().addAll("Property ID","Buyer Mobile","Seller Mobile");
        cmbSearchBy.getSelectionModel().selectFirst();
        txtSearchValue.setPromptText("Enter Property ID");
        changePlaceholder(null);
        cmbStatus.getItems().addAll("All","Ongoing","Completed","Cancelled");
        cmbStatus.getSelectionModel().selectFirst();
        createCol();
        loadAllDeals();
    }

    void createCol(){
        TableColumn<DealsBean,String> didcol=new TableColumn<DealsBean,String>("Deal Id");
        didcol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("did"));

        TableColumn<DealsBean,String> pidcol=new TableColumn<DealsBean,String>("Property Id");
        pidcol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("pid"));

        TableColumn<DealsBean,String> snamecol=new TableColumn<DealsBean,String>("Seller");
        snamecol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("sname"));

        TableColumn<DealsBean,String> smobcol=new TableColumn<DealsBean,String>("Seller Mobile");
        smobcol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("smob"));

        TableColumn<DealsBean,String> bnamecol=new TableColumn<DealsBean,String>("Buyer");
        bnamecol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("bname"));

        TableColumn<DealsBean,String> bmobcol=new TableColumn<DealsBean,String>("Buyer Mobile");
        bmobcol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("bmob"));

        TableColumn<DealsBean,String> amtcol=new TableColumn<DealsBean,String>("Final Amount");
        formatCurrencyColumn(amtcol);
        amtcol.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("famt"));

        TableColumn<DealsBean,String> deal=new TableColumn<DealsBean,String>("Deal Date");
        deal.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("dealDate"));

        TableColumn<DealsBean,String> reg=new TableColumn<DealsBean,String>("Registry Date");
        reg.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("registryDate"));

        TableColumn<DealsBean,String> comm=new TableColumn<DealsBean,String>("Commission");
        formatCurrencyColumn(comm);
        comm.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("commission"));

        TableColumn<DealsBean,String> status=new TableColumn<DealsBean,String>("Status");
        status.setCellValueFactory(new PropertyValueFactory<DealsBean,String>("status"));

        tblDeals.getColumns().addAll(didcol,pidcol,snamecol,smobcol,bnamecol,bmobcol,amtcol,deal,reg,comm,status);
        tblDeals.setFixedCellSize(40);
        tblDeals.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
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
        alert.initOwner(cmbSearchBy.getScene().getWindow());
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    void showmsg(String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(cmbSearchBy.getScene().getWindow());
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void formatCurrencyColumn(TableColumn<DealsBean, String> column) {
        column.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null || item.isBlank()) {
                    setText(null);
                } else {
                    try {
                        setText("₹ " + String.format("%,d", Long.parseLong(item)));
                    } catch (NumberFormatException e) {
                        setText(item);
                    }
                }
            }
        });
    }

}
