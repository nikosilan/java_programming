package view;

import controller.CurrencyController;
import entity.Currency;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;


public class CurrencyView {

    private static final String ERROR_STYLE = "-fx-text-fill: #b00020;";
    private static final String OK_STYLE = "-fx-text-fill: black; -fx-font-weight: bold;";

    private final CurrencyController controller;

    private final TextField amountField = new TextField();
    private final ComboBox<Currency> fromBox = new ComboBox<>();
    private final ComboBox<Currency> toBox = new ComboBox<>();
    private final Button convertButton = new Button("Convert");
    private final Button reloadButton = new Button("Reload currencies");
    private final Label resultLabel = new Label();
    private final Label messageLabel = new Label();

    public CurrencyView(CurrencyController controller) {
        this.controller = controller;
    }

    public void show(Stage stage) {
        amountField.setPromptText("Amount");
        fromBox.setMaxWidth(Double.MAX_VALUE);
        toBox.setMaxWidth(Double.MAX_VALUE);
        messageLabel.setWrapText(true);
        messageLabel.setStyle(ERROR_STYLE);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        ColumnConstraints labels = new ColumnConstraints();
        labels.setHalignment(HPos.RIGHT);
        ColumnConstraints fields = new ColumnConstraints(240);
        grid.getColumnConstraints().addAll(labels, fields);

        grid.add(new Label("Amount:"), 0, 0);
        grid.add(amountField, 1, 0);
        grid.add(new Label("From:"), 0, 1);
        grid.add(fromBox, 1, 1);
        grid.add(new Label("To:"), 0, 2);
        grid.add(toBox, 1, 2);

        convertButton.setDefaultButton(true);
        convertButton.setOnAction(e -> convert());
        reloadButton.setOnAction(e -> loadCurrencies());

        VBox root = new VBox(15, grid, convertButton, resultLabel, messageLabel, reloadButton);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        loadCurrencies();

        stage.setTitle("Currency Converter");
        stage.setScene(new Scene(root, 420, 360));
        stage.show();
    }

    
    private void loadCurrencies() {
        resultLabel.setText("");
        try {
            List<Currency> currencies = controller.getCurrencies();
            fromBox.getItems().setAll(currencies);
            toBox.getItems().setAll(currencies);
            if (currencies.size() >= 2) {
                fromBox.getSelectionModel().select(0);
                toBox.getSelectionModel().select(1);
            }
            convertButton.setDisable(currencies.isEmpty());
            messageLabel.setText(currencies.isEmpty() ? "No currencies found in the database." : "");
        } catch (SQLException e) {
            showDatabaseError(e);
            convertButton.setDisable(true);
        }
    }

    private void convert() {
        resultLabel.setText("");
        messageLabel.setText("");

        Currency from = fromBox.getValue();
        Currency to = toBox.getValue();
        if (from == null || to == null) {
            showError("Please select both currencies.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountField.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            showError("Please enter a valid number as the amount.");
            return;
        }
        if (amount < 0) {
            showError("The amount cannot be negative.");
            return;
        }

        try {
            double result = controller.convert(amount, from.getAbbreviation(), to.getAbbreviation());
            resultLabel.setStyle(OK_STYLE);
            resultLabel.setText(String.format("%.2f %s = %.2f %s",
                    amount, from.getAbbreviation(), result, to.getAbbreviation()));
        } catch (SQLException e) {
            showDatabaseError(e);
        }
    }

    private void showDatabaseError(SQLException e) {
        resultLabel.setText("");
        showError("Could not fetch data from the database. Please check that the database "
                + "is running and try again.\n(" + e.getMessage() + ")");
    }

    private void showError(String message) {
        messageLabel.setStyle(ERROR_STYLE);
        messageLabel.setText(message);
    }
}
