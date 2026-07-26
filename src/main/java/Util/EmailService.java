package Util;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailService {
    static final Dotenv dotenv = Dotenv.load();
    static final String from=dotenv.get("EMAIL_USERNAME");
    static final String pass=dotenv.get("EMAIL_APP_PASSWORD");

    private static boolean sendHtmlEmail(String toEmail,String subject,String htmlContent){
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            Session session = Session.getInstance(props,
                    new Authenticator() {
                        @Override
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(from,pass);
                        }
                    });
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(htmlContent, "text/html; charset=UTF-8");
            Transport.send(message);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public static boolean sendWelcomeEmail(String toEmail,String name,String mobile,String customerType){
        return sendHtmlEmail(toEmail,"Welcome to EstateFlow",EmailTemplates.welcomeTemplate(name,customerType,mobile,toEmail)
        );
    }

    public static boolean sendCustomerDeletionEmail(String customerName,String toEmail){
        return sendHtmlEmail(toEmail,"Your EstateFlow Profile Has Been Removed",EmailTemplates.customerDeletionTemplate(customerName));

    }

    public static boolean sendPropertyAddedEmail(String toEmail,String customerName,String propertyId,String propertyType,String city,String location,String size,String facing,String expectedPrice,String status){
            return sendHtmlEmail(toEmail,"Property Successfully Listed on EstateFlow",
                    EmailTemplates.propertyAddedTemplate(customerName,propertyId,propertyType,city,location,size,facing,expectedPrice,status));
    }

    public static boolean sendPropertyUpdatedEmail(String toEmail,String customerName,String propertyId,String propertyType,String city,String location,String size,String facing,String expectedPrice,String status){
        return sendHtmlEmail(toEmail,"Your Property Details Have Been Updated",
                EmailTemplates.propertyUpdatedTemplate(customerName,propertyId, propertyType, city, location, size, facing, expectedPrice, status)
        );
    }

    public static boolean sendPropertyDeletionEmail(String toEmail, String customerName, String propertyId, String propertyType, String city, String location, String size){
        return sendHtmlEmail(toEmail,"Property Removed from EstateFlow",
                EmailTemplates.propertyDeletionTemplate(customerName, propertyId, propertyType, city, location, size));
    }

    public static boolean sendSellerDealOngoingEmail(String toEmail,String sellerName,String propertyId,String buyerName,String finalAmount,String advanceReceived,String balanceCommission,String dealDate) {
        String subject = "Property Deal Initiated";
        String body = EmailTemplates.sellerDealOngoingTemplate(sellerName,propertyId,buyerName,finalAmount,advanceReceived,balanceCommission,dealDate);
        return sendHtmlEmail(toEmail, subject, body);
    }

    public static boolean sendBuyerDealOngoingEmail(String toEmail,String buyerName,String propertyId,String sellerName,String finalAmount,String downPayment,String balanceDue,String dealDate) {
        String subject = "Property Purchase Initiated";
        String body = EmailTemplates.buyerDealOngoingTemplate(buyerName,propertyId,sellerName,finalAmount,downPayment,balanceDue,dealDate);
        return sendHtmlEmail(toEmail, subject, body);
    }

    public static boolean sendSellerDealCompletedEmail(String toEmail,String sellerName,String propertyId,String buyerName,String finalAmount,String totalCommission,String advanceCommission,String balanceCommission,String registryDate) {
        String subject = "Property Deal Completed";
        String body = EmailTemplates.sellerDealCompletedTemplate(sellerName,propertyId,buyerName,finalAmount,totalCommission,advanceCommission,balanceCommission,registryDate);
        return sendHtmlEmail(toEmail, subject, body);
    }

    public static boolean sendBuyerDealCompletedEmail(String toEmail,String buyerName,String propertyId,String sellerName,String finalAmount,String downPayment,String balanceDue,String registryDate) {
        String subject = "Congratulations on Your New Property";
        String body = EmailTemplates.buyerDealCompletedTemplate(buyerName,propertyId,sellerName,finalAmount,downPayment,balanceDue,registryDate);
        return sendHtmlEmail(toEmail, subject, body);
    }

    public static boolean sendSellerDealCancelledEmail(String toEmail,String sellerName,String propertyId,String buyerName,String finalAmount,String cancellationDate) {
        String subject = "Property Deal Cancelled";
        String body = EmailTemplates.sellerDealCancelledTemplate(sellerName,propertyId,buyerName,finalAmount,cancellationDate);
        return sendHtmlEmail(toEmail, subject, body);
    }

    public static boolean sendBuyerDealCancelledEmail(String toEmail,String buyerName,String propertyId,String sellerName,String finalAmount,String cancellationDate) {
        String subject = "Property Purchase Cancelled";
        String body = EmailTemplates.buyerDealCancelledTemplate(buyerName,propertyId,sellerName,finalAmount,cancellationDate);
        return sendHtmlEmail(toEmail, subject, body);
    }
}
