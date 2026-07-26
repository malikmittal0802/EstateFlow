package Util;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Toast {

    public static void success(Stage stage, String title, String message) {
        show(stage, "✓", "#4CAF50", title, message);
    }

    public static void error(Stage stage, String title, String message) {
        show(stage, "✕", "#E53935", title, message);
    }

    public static void warning(Stage stage, String title, String message) {
        show(stage, "⚠", "#FB8C00", title, message);
    }

    public static void info(Stage stage, String title, String message) {
        show(stage, "ℹ", "#2196F3", title, message);
    }

    private static void show(Stage stage,
                             String icon,
                             String borderColor,
                             String title,
                             String message) {

        Popup popup = new Popup();

        VBox root = new VBox(6);
        root.setPadding(new Insets(15));
        root.setPrefWidth(330);

        Label lblTitle = new Label(icon + "  " + title);
        lblTitle.setStyle("""
                -fx-font-size:15px;
                -fx-font-weight:bold;
                -fx-text-fill:white;
                """);

        Label lblMessage = new Label(message);
        lblMessage.setWrapText(true);
        lblMessage.setTextFill(Color.web("#D6D9DD"));
        lblMessage.setStyle("""
                -fx-font-size:13px;
                """);

        VBox.setVgrow(lblMessage, Priority.ALWAYS);

        root.getChildren().addAll(lblTitle, lblMessage);

        root.setStyle("""
                -fx-background-color:#232B36;
                -fx-background-radius:12;
                -fx-border-radius:12;
                -fx-effect:dropshadow(gaussian, rgba(0,0,0,0.35),15,0.3,0,4);
                """
                + "-fx-border-color:" + borderColor + ";"
                + "-fx-border-width:3;");

        popup.getContent().add(root);

        popup.show(stage);

        root.applyCss();
        root.layout();

        Bounds bounds = root.getLayoutBounds();

        popup.setX(stage.getX() + stage.getWidth() - bounds.getWidth() - 20);
        popup.setY(stage.getY() + 25);

        root.setOpacity(0);

        TranslateTransition slide = new TranslateTransition(Duration.millis(300), root);
        slide.setFromX(50);
        slide.setToX(0);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), root);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);

        PauseTransition wait = new PauseTransition(Duration.seconds(3));

        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), root);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);

        slide.play();
        fadeIn.play();

        wait.setOnFinished(e -> fadeOut.play());

        fadeOut.setOnFinished(e -> popup.hide());

        wait.play();
    }
}