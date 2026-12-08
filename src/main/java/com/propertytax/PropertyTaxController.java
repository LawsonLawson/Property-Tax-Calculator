package com.propertytax;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class PropertyTaxController {
    private final PropertyTaxCalculator calculator = new PropertyTaxCalculator();
    private final DecimalFormat currencyFormat = createCurrencyFormat();

    @FXML
    private TextField propertyValueField;

    @FXML
    private Label validationLabel;

    @FXML
    private Label actualPropertyValueLabel;

    @FXML
    private Label assessmentValueLabel;

    @FXML
    private Label propertyTaxLabel;

    @FXML
    private void initialize() {
        actualPropertyValueLabel.setText("$0.00");
        assessmentValueLabel.setText("$0.00");
        propertyTaxLabel.setText("$0.00");
        propertyValueField.setOnAction(event -> calculateTax());
    }

    @FXML
    private void calculateTax() {
        clearResults();
        String input = propertyValueField.getText().trim();

        if (input.isEmpty()) {
            showValidation("Please enter a property value.");
            return;
        }

        if (!input.matches("(?:\\d+(?:\\.\\d*)?|\\.\\d+)")) {
            showValidation("Enter a valid number without letters or symbols.");
            return;
        }

        try {
            BigDecimal actualValue = new BigDecimal(input);
            calculator.validate(actualValue);

            BigDecimal assessmentValue = calculator.calculateAssessmentValue(actualValue);
            BigDecimal propertyTax = calculator.calculatePropertyTax(actualValue);

            actualPropertyValueLabel.setText(currencyFormat.format(actualValue));
            assessmentValueLabel.setText(currencyFormat.format(assessmentValue));
            propertyTaxLabel.setText(currencyFormat.format(propertyTax));
            validationLabel.setText("Calculation complete.");
            validationLabel.getStyleClass().remove("validation-error");
            validationLabel.getStyleClass().add("validation-success");
        } catch (IllegalArgumentException | ArithmeticException exception) {
            showValidation(exception.getMessage() != null
                    ? exception.getMessage()
                    : "Unable to calculate the property tax.");
        }
    }

    @FXML
    private void clear() {
        propertyValueField.clear();
        validationLabel.setText("");
        validationLabel.getStyleClass().removeAll("validation-error", "validation-success");
        clearResults();
        propertyValueField.requestFocus();
    }

    private void clearResults() {
        actualPropertyValueLabel.setText("$0.00");
        assessmentValueLabel.setText("$0.00");
        propertyTaxLabel.setText("$0.00");
        validationLabel.getStyleClass().removeAll("validation-error", "validation-success");
    }

    private void showValidation(String message) {
        validationLabel.setText(message);
        validationLabel.getStyleClass().remove("validation-success");
        validationLabel.getStyleClass().add("validation-error");
        actualPropertyValueLabel.setText("$0.00");
        assessmentValueLabel.setText("$0.00");
        propertyTaxLabel.setText("$0.00");
    }

    private static DecimalFormat createCurrencyFormat() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setCurrencySymbol("$");
        DecimalFormat format = new DecimalFormat(
                "\u00a4#,##0.00", symbols);
        format.setCurrency(java.util.Currency.getInstance("USD"));
        format.setGroupingUsed(true);
        format.setMinimumFractionDigits(2);
        format.setMaximumFractionDigits(2);
        return format;
    }
}
