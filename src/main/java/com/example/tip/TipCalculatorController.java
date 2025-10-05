package com.example.tip;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {

    @FXML private TextField amountTextField;
    @FXML private Slider tipPercentageSlider;
    @FXML private Label tipPercentageLabel;
    @FXML private TextField tipTextField;
    @FXML private TextField totalTextField;
    @FXML private Button calculateButton;

    private final NumberFormat currency = NumberFormat.getCurrencyInstance();

    @FXML
    private void initialize() {
        tipPercentageLabel.setText(String.format("%d%%", (int) tipPercentageSlider.getValue()));
        tipTextField.setEditable(false);
        totalTextField.setEditable(false);

        tipPercentageSlider.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                tipPercentageLabel.setText(String.format("%d%%", newValue.intValue()));
            }
        });

        calculateButton.setOnAction(e -> calculate());
    }

    private void calculate() {
        try {
            String raw = amountTextField.getText().trim();
            if (raw.isEmpty()) {
                tipTextField.setText("");
                totalTextField.setText("");
                return;
            }
            BigDecimal amount = new BigDecimal(raw);
            BigDecimal percent = BigDecimal.valueOf(tipPercentageSlider.getValue()).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
            BigDecimal tip = amount.multiply(percent).setScale(2, RoundingMode.HALF_UP);
            BigDecimal total = amount.add(tip).setScale(2, RoundingMode.HALF_UP);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            tipTextField.setText("—");
            totalTextField.setText("—");
        }
    }
}
