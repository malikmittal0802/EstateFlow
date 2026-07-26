package Util;

public class EmailTemplates {
    public static String welcomeTemplate(String name,String email,String mobile,String type){
        return """
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
</head>

<body style="margin:0;
             padding:30px;
             background:#F4F6F9;
             font-family:Arial, Helvetica, sans-serif;">

<div style="max-width:650px;
            margin:auto;
            background:#FFFFFF;
            border-radius:12px;
            overflow:hidden;
            box-shadow:0 4px 15px rgba(0,0,0,0.15);">

    <!-- Header -->

    <div style="background:#232B36;
                padding:30px;
                text-align:center;">

        <h1 style="margin:0;
                   color:#FFFFFF;
                   font-size:32px;">
            🏠 EstateFlow
        </h1>

        <p style="margin-top:10px;
                  color:#D6D9DD;
                  font-size:15px;">
            Your Trusted Real Estate Assistant
        </p>

    </div>

    <!-- Body -->

    <div style="padding:35px;">

        <h2 style="margin-top:0;
                   color:#232B36;">
            Welcome to EstateFlow!
        </h2>

        <p style="font-size:16px;
                  color:#444;">
            Dear <b>%s</b>,
        </p>

        <p style="font-size:15px;
                  line-height:1.7;
                  color:#555;">

            Thank you for choosing <b>EstateFlow</b>.

            <br><br>

            We're delighted to welcome you! Your customer profile has been successfully created, and we're excited to assist you throughout your real estate journey.

        </p>

        <!-- Customer Details -->

        <table style="width:100%%;
                      margin-top:25px;
                      border-collapse:collapse;
                      font-size:15px;">

            <tr style="background:#F7F8FA;">
                <td style="padding:14px;"><b>Customer Name</b></td>
                <td style="padding:14px;">%s</td>
            </tr>

            <tr>
                <td style="padding:14px;"><b>Customer Type</b></td>
                <td style="padding:14px;">%s</td>
            </tr>

            <tr style="background:#F7F8FA;">
                <td style="padding:14px;"><b>Mobile</b></td>
                <td style="padding:14px;">%s</td>
            </tr>

            <tr>
                <td style="padding:14px;"><b>Email</b></td>
                <td style="padding:14px;">%s</td>
            </tr>

        </table>

        <p style="margin-top:35px;
                  line-height:1.7;
                  color:#555;">

            If you have any questions or need assistance, our team is always here to help.

        </p>

        <p style="margin-top:30px;
                  color:#444;">

            Warm Regards,

            <br><br>

            <b>EstateFlow Team</b>

            <br>

            <span style="color:#B5652D;">
                Your Trusted Real Estate Assistant
            </span>

        </p>

    </div>

    <!-- Footer -->

    <div style="background:#232B36;
                color:#D6D9DD;
                text-align:center;
                padding:18px;
                font-size:13px;">

        This is an automated email. Please do not reply to this message.

        <br><br>

        © 2026 EstateFlow. All Rights Reserved.

    </div>

</div>

</body>
</html>
""".formatted(name,name,type, mobile, email);

    }

    public static String customerDeletionTemplate(String name) {

        return """
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
</head>

<body style="margin:0;
             padding:30px;
             background:#F4F6F9;
             font-family:Arial, Helvetica, sans-serif;">

<div style="max-width:650px;
            margin:auto;
            background:#FFFFFF;
            border-radius:12px;
            overflow:hidden;
            box-shadow:0 4px 15px rgba(0,0,0,0.15);">

    <!-- Header -->

    <div style="background:#232B36;
                padding:30px;
                text-align:center;">

        <h1 style="margin:0;
                   color:#FFFFFF;
                   font-size:32px;">
            🏠 EstateFlow
        </h1>

        <p style="margin-top:10px;
                  color:#D6D9DD;
                  font-size:15px;">
            Your Trusted Real Estate Assistant
        </p>

    </div>

    <!-- Body -->

    <div style="padding:35px;">

        <h2 style="margin-top:0;
                   color:#C62828;">
            Account Deletion Confirmation
        </h2>

        <p style="font-size:16px;color:#444;">
            Dear <b>%s</b>,
        </p>

        <p style="font-size:15px;
                  line-height:1.7;
                  color:#555;">

            This email confirms that your EstateFlow customer profile has been
            successfully deleted as requested.

        </p>

        <div style="
            background:#F8F9FA;
            border-left:5px solid #C62828;
            padding:18px;
            margin-top:25px;
            line-height:1.8;
            color:#444;">

            <b>The following information has been removed from our records:</b>

            <ul style="margin-top:10px;">

                <li>Customer Profile</li>

                <li>Listed Properties</li>

                <li>Property Images</li>

                <li>Associated Deal Records</li>

            </ul>

        </div>

        <p style="margin-top:30px;
                  line-height:1.7;
                  color:#555;">

            As a result, your EstateFlow account is no longer active and you
            will no longer receive communications from us.

        </p>

        <p style="line-height:1.7;
                  color:#555;">

            If this deletion was not requested by you or you believe it was
            performed in error, please contact us immediately.

        </p>

        <p style="margin-top:30px;
                  line-height:1.7;
                  color:#555;">

            Thank you for choosing EstateFlow. It has been our pleasure to
            assist you throughout your real estate journey.

        </p>

        <p style="margin-top:35px;">

            Warm Regards,

            <br><br>

            <b>EstateFlow Team</b>

            <br>

            <span style="color:#B5652D;">
                Your Trusted Real Estate Assistant
            </span>

        </p>

    </div>

    <!-- Footer -->

    <div style="background:#232B36;
                color:#D6D9DD;
                text-align:center;
                padding:18px;
                font-size:13px;">

        This is an automated email. Please do not reply.

        <br><br>

        © 2026 EstateFlow. All Rights Reserved.

    </div>

</div>

</body>
</html>
""".formatted(name);
    }

    private static String header(String title) {
        return """
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>

<body style="margin:0;
padding:30px;
background:#F4F6F9;
font-family:Arial,Helvetica,sans-serif;">

<div style="max-width:650px;
margin:auto;
background:#FFFFFF;
border-radius:12px;
overflow:hidden;
box-shadow:0 4px 15px rgba(0,0,0,.15);">

<div style="background:#232B36;
padding:30px;
text-align:center;">

<h1 style="margin:0;color:#FFFFFF;font-size:32px;">
🏠 EstateFlow
</h1>

<p style="margin-top:10px;
color:#D6D9DD;
font-size:15px;">
Your Trusted Real Estate Assistant
</p>

</div>

<div style="padding:35px;">

<h2 style="margin-top:0;color:#232B36;">
%s
</h2>
""".formatted(title);
    }
    private static String footer() {
        return """
<p style="margin-top:35px;">
Warm Regards,<br><br>

<b>EstateFlow Team</b><br>

<span style="color:#B5652D;">
Your Trusted Real Estate Assistant
</span>

</p>

</div>

<div style="background:#232B36;
color:#D6D9DD;
text-align:center;
padding:18px;
font-size:13px;">

This is an automated email.
Please do not reply.

<br><br>

© 2026 EstateFlow. All Rights Reserved.

</div>

</div>

</body>
</html>
""";
    }

    public static String propertyAddedTemplate(String customerName,String propertyId,String propertyType,String city,String location,String size,String facing,String expectedPrice,String status){
        return header("Property Listed Successfully") +
                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Thank you for choosing <b>EstateFlow</b>.
    <br><br>
    Your property has been successfully listed with us. Our team will now begin
    assisting you in finding suitable buyers and keeping you updated throughout
    the selling process.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Property Type</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>City</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Location</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Area</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Facing</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Expected Price</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#4CAF50;font-weight:bold;">%s</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    What's Next?
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Your property has been securely registered.</li>
    <li>Our team will begin connecting you with potential buyers.</li>
    <li>You will receive updates whenever there is progress on your property.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for trusting EstateFlow.
    We look forward to helping you complete a successful property transaction.
    </p>
    """
                        .formatted(customerName,propertyId,propertyType,city,location,size,facing,expectedPrice,status)+footer();
    }

    public static String propertyUpdatedTemplate(String customerName, String propertyId, String propertyType, String city, String location, String size, String facing, String expectedPrice, String status){

        return header("Property Details Updated")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Your property details have been successfully updated in
    <b>EstateFlow</b>.
    <br><br>
    The latest information is now reflected in our records and will be
    used while assisting you with your property transactions.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Property Type</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>City</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Location</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Area</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Facing</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Expected Price</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#2196F3;font-weight:bold;">%s</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    Update Successful
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Your property information has been updated successfully.</li>
    <li>All future enquiries will use these latest details.</li>
    <li>If you need to make additional changes, you may contact our team at any time.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for keeping your property information up to date.
    EstateFlow remains committed to providing you with the best real estate assistance.
    </p>
    """
                        .formatted(
                                customerName,
                                propertyId,
                                propertyType,
                                city,
                                location,
                                size,
                                facing,
                                expectedPrice,
                                status
                        )

                +

                footer();
    }

    public static String propertyDeletionTemplate(String customerName,String propertyId,String propertyType,String city,String location,String size){

        return header("Property Removed Successfully")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    This email confirms that your property has been successfully removed
    from <b>EstateFlow</b> as requested.
    <br><br>
    The property will no longer appear in our listings.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Property Type</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>City</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Location</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Area</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    </table>
    
    <p style="margin-top:30px;color:#555;line-height:1.8;">
    If this property was removed by mistake or you wish to list it again,
    you can contact the EstateFlow team or add the property again at any time.
    </p>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for choosing EstateFlow.
    We look forward to serving you again.
    </p>
    """
                        .formatted(
                                customerName,
                                propertyId,
                                propertyType,
                                city,
                                location,
                                size
                        )

                +

                footer();
    }

    public static String sellerDealOngoingTemplate(String sellerName, String propertyId, String buyerName, String finalAmount, String advanceReceived, String balanceCommission, String dealDate) {

        return header("Property Deal Initiated")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Congratulations! A buyer has been matched for your property.
    Your transaction has now entered the <b>Ongoing</b> stage.
    Our team will coordinate the remaining formalities and keep you updated.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Buyer</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Final Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Advance Commission</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Balance Commission</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Deal Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#4CAF50;font-weight:bold;">Ongoing</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    What's Next?
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Our team will coordinate the registry process.</li>
    <li>We'll keep you informed about every important update.</li>
    <li>A completion confirmation email will be sent once the deal is finalized.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for choosing EstateFlow to manage your property transaction.
    </p>
    """
                        .formatted(
                                sellerName,
                                propertyId,
                                buyerName,
                                finalAmount,
                                advanceReceived,
                                balanceCommission,
                                dealDate
                        )

                +

                footer();
    }

    public static String buyerDealOngoingTemplate(String buyerName, String propertyId, String sellerName, String finalAmount, String downPayment, String balanceDue,String dealDate) {

        return header("Property Purchase Initiated")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Congratulations! Your property purchase process has officially begun.
    The transaction is currently marked as <b>Ongoing</b> and our team will
    assist you until the registry is successfully completed.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Seller</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Final Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Down Payment</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Balance Due</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Deal Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#4CAF50;font-weight:bold;">Ongoing</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    What's Next?
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Our team will coordinate all documentation and registry formalities.</li>
    <li>You will receive updates whenever there is progress in the transaction.</li>
    <li>A confirmation email will be sent once the purchase is successfully completed.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for choosing EstateFlow.
    We are committed to making your property buying experience smooth and hassle-free.
    </p>
    """
                        .formatted(
                                buyerName,
                                propertyId,
                                sellerName,
                                finalAmount,
                                downPayment,
                                balanceDue,
                                dealDate
                        )

                +

                footer();
    }

    public static String sellerDealCompletedTemplate(String sellerName, String propertyId, String buyerName, String finalAmount, String totalCommission, String advanceCommission, String balanceCommission, String registryDate) {

        return header("Property Deal Completed")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Congratulations! Your property transaction has been successfully completed.
    All necessary formalities have been finalized and the registry process has been completed.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Buyer</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Final Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Total Commission</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Advance Commission</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Balance Commission</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Registry Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#2196F3;font-weight:bold;">Completed</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    Congratulations!
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Your property has been successfully sold.</li>
    <li>The registry process has been completed successfully.</li>
    <li>Thank you for trusting EstateFlow with your property transaction.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    We sincerely appreciate the opportunity to assist you. We look forward to serving you again for your future real estate needs.
    </p>
    """
                        .formatted(
                                sellerName,
                                propertyId,
                                buyerName,
                                finalAmount,
                                totalCommission,
                                advanceCommission,
                                balanceCommission,
                                registryDate
                        )

                +

                footer();
    }

    public static String buyerDealCompletedTemplate(String buyerName,String propertyId,String sellerName,String finalAmount,String downPayment,String balanceDue,String registryDate) {

        return header("Congratulations on Your New Property")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    Congratulations! Your property purchase has been successfully completed.
    The registry has been finalized and you are now the proud owner of your new property.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Seller</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Purchase Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Down Payment</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Balance Due</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Registry Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#2196F3;font-weight:bold;">Completed</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    Congratulations!
    </h3>
    
    <ul style="line-height:1.8;color:#555;">
    <li>Your property purchase has been completed successfully.</li>
    <li>The registry process has been finalized.</li>
    <li>We wish you happiness and success in your new property.</li>
    </ul>
    
    <p style="margin-top:25px;color:#555;line-height:1.7;">
    Thank you for choosing EstateFlow for your real estate journey.
    We appreciate your trust and look forward to serving you again.
    </p>
    """
                        .formatted(
                                buyerName,
                                propertyId,
                                sellerName,
                                finalAmount,
                                downPayment,
                                balanceDue,
                                registryDate
                        )

                +

                footer();
    }

    public static String sellerDealCancelledTemplate(String sellerName,String propertyId,String buyerName,String finalAmount,String cancellationDate) {

        return header("Property Deal Cancelled")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    This email is to inform you that the property deal associated with your listing has been
    <b>cancelled</b>. No further action will be taken for this transaction.
    If you wish to relist your property or initiate another deal, our team will be happy to assist you.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Buyer</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Final Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Cancellation Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#FB8C00;font-weight:bold;">Cancelled</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    Need Assistance?
    </h3>
    
    <p style="color:#555;line-height:1.7;">
    If you would like to relist this property or explore new opportunities,
    EstateFlow is always here to help.
    </p>
    """
                        .formatted(
                                sellerName,
                                propertyId,
                                buyerName,
                                finalAmount,
                                cancellationDate
                        )

                +

                footer();
    }

    public static String buyerDealCancelledTemplate(String buyerName,String propertyId,String sellerName,String finalAmount,String cancellationDate) {

        return header("Property Purchase Cancelled")

                +

                """
    <p style="font-size:16px;color:#444;">
    Dear <b>%s</b>,
    </p>
    
    <p style="font-size:15px;line-height:1.7;color:#555;">
    We regret to inform you that your property purchase process has been
    <b>cancelled</b>. No further action is required for this transaction.
    If you are interested in other available properties, our team will be happy to assist you in finding the right one.
    </p>
    
    <table style="width:100%%;border-collapse:collapse;margin-top:25px;font-size:15px;">
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Property ID</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Seller</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Final Amount</b></td>
    <td style="padding:12px;">₹ %s</td>
    </tr>
    
    <tr>
    <td style="padding:12px;"><b>Cancellation Date</b></td>
    <td style="padding:12px;">%s</td>
    </tr>
    
    <tr style="background:#F7F8FA;">
    <td style="padding:12px;"><b>Status</b></td>
    <td style="padding:12px;">
    <span style="color:#FB8C00;font-weight:bold;">Cancelled</span>
    </td>
    </tr>
    
    </table>
    
    <h3 style="margin-top:30px;color:#232B36;">
    Looking for Another Property?
    </h3>
    
    <p style="color:#555;line-height:1.7;">
    Our team would be delighted to help you find another property that meets your requirements.
    Thank you for considering EstateFlow for your real estate journey.
    </p>
    """
                        .formatted(
                                buyerName,
                                propertyId,
                                sellerName,
                                finalAmount,
                                cancellationDate
                        )

                +

                footer();
    }

}

