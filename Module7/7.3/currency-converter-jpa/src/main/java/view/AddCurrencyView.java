package view;

import controller.CurrencyController;
import jakarta.persistence.PersistenceException;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class AddCurrencyView {

    private static final String ERROR_STYLE = "-fx-text-fill: #b00020;";

    private final CurrencyController controller;

    private final TextField abbreviationField = new TextField();
    private final TextField nameField = new TextField();
    private final TextField rateField = new TextField();
    private final Label messageLabel = new Label();

    private boolean added = false;

    public AddCurrencyView(CurrencyController controller) {
        this.controller = controller;
    }

  
    public boolean showAndWait(Stage owner) {
        Stage newStage = new Stage();
        newStage.initOwner(owner);
        newStage.initModality(Modality.WINDOW_MODAL);
        newStage.setTitle("Add currency");

        abbreviationField.setPromptText("e.g. PLN");
        nameField.setPromptText("e.g. Polish Zloty");
        rateField.setPromptText("Rate relative to EUR, e.g. 4.3");
        messageLabel.setWrapText(true);
        messageLabel.setStyle(ERROR_STYLE);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        ColumnConstraints labels = new ColumnConstraints();
        labels.setHalignment(HPos.RIGHT);
        grid.getColumnConstraints().addAll(labels, new ColumnConstraints(240));
        grid.add(new Label("Abbreviation:"), 0, 0);
        grid.add(abbreviationField, 1, 0);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Rate (per 1 EUR):"), 0, 2);
        grid.add(rateField, 1, 2);

        Button saveButton = new Button("Save");
        saveButton.setDefaultButton(true);
        saveButton.setOnAction(e -> save(newStage));
        Button cancelButton = new Button("Cancel");
        cancelButton.setCancelButton(true);
        cancelButton.setOnAction(e -> newStage.close());
        HBox buttons = new HBox(10, saveButton, cancelButton);
        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, grid, buttons, messageLabel);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        newStage.setScene(new Scene(root, 420, 270));
        newStage.showAndWait();
        return added;
    }

    private void save(Stage stage) {
        messageLabel.setText("");

        double rate;
        try {
            rate = Double.parseDouble(rateField.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid number as the exchange rate.");
            return;
        }

        try {
            controller.addCurrency(abbreviationField.getText(), nameField.getText(), rate);
            added = true;
            stage.close();
        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        } catch (PersistenceException e) {
            messageLabel.setText("Could not save the currency to the database. Please check that "
                    + "the database is running and try again.\n(" + CurrencyView.rootMessage(e) + ")");
        }
    }
}
