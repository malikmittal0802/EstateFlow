package Util;

import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

public class Formats {
     public static void allowNumbersOnly(TextField txt) {
        txt.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change;
            }
            return null;
        }));
    }

    public static void allowMobileOnly(TextField txt) {
        txt.setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d{0,10}")) {
                return change;
            }
            return null;
        }));
    }




}
