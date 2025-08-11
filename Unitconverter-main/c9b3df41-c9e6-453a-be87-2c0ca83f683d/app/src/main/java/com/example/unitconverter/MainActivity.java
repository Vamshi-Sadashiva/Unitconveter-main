
package com.example.unitconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputValue;
    Spinner fromUnitSpinner, toUnitSpinner;
    Button convertButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputValue = findViewById(R.id.inputValue);
        fromUnitSpinner = findViewById(R.id.fromUnit);
        toUnitSpinner = findViewById(R.id.toUnit);
        convertButton = findViewById(R.id.convertButton);
        resultText = findViewById(R.id.resultText);

        String[] units = {"Centimeters", "Meters", "Kilograms", "Grams"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, units);
        fromUnitSpinner.setAdapter(adapter);
        toUnitSpinner.setAdapter(adapter);

        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                convertUnits();
            }
        });
    }

    private void convertUnits() {
        String inputStr = inputValue.getText().toString();
        if (inputStr.isEmpty()) {
            resultText.setText("Please enter a value");
            return;
        }

        double input = Double.parseDouble(inputStr);
        String fromUnit = fromUnitSpinner.getSelectedItem().toString();
        String toUnit = toUnitSpinner.getSelectedItem().toString();
        double result = 0.0;

        if (fromUnit.equals("Centimeters") && toUnit.equals("Meters")) {
            result = input / 100;
        } else if (fromUnit.equals("Meters") && toUnit.equals("Centimeters")) {
            result = input * 100;
        } else if (fromUnit.equals("Grams") && toUnit.equals("Kilograms")) {
            result = input / 1000;
        } else if (fromUnit.equals("Kilograms") && toUnit.equals("Grams")) {
            result = input * 1000;
        } else if (fromUnit.equals(toUnit)) {
            result = input;
        } else {
            resultText.setText("Conversion not supported");
            return;
        }

        resultText.setText("Result: " + result);
    }
}
