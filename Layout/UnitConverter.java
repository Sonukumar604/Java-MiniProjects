import java.awt.*;
import java.awt.event.*;

public class UnitConverter extends Frame implements ActionListener, ItemListener {

    Label catLabel, typeLabel, inLabel, outLabel, statusLabel;
    Choice conversionCategory, conversionChoice;
    TextField inputField, resultField;
    Button calcBtn, clearBtn;

    Panel selectionPanel, ioPanel, actionPanel;

    public UnitConverter() {
        setTitle("Unit Converter");
        setSize(480, 340);
        setLayout(new BorderLayout(10, 10));

        // 1. Top Panel - GridLayout(2, 2) for Category & Conversion Type
        selectionPanel = new Panel(new GridLayout(2, 2, 10, 10));

        catLabel = new Label("  Conversion Category:");
        conversionCategory = new Choice();
        conversionCategory.add("Distance");
        conversionCategory.add("Weight");
        conversionCategory.add("Temperature");

        typeLabel = new Label("  Select Conversion:");
        conversionChoice = new Choice();
        loadDistanceChoices();

        selectionPanel.add(catLabel);
        selectionPanel.add(conversionCategory);
        selectionPanel.add(typeLabel);
        selectionPanel.add(conversionChoice);

        // 2. Center Panel - GridLayout(2, 2) for Input & Result
        ioPanel = new Panel(new GridLayout(2, 2, 10, 10));

        inLabel = new Label("  Input Value:");
        inputField = new TextField();

        outLabel = new Label("  Converted Result:");
        resultField = new TextField();
        resultField.setEditable(false);

        ioPanel.add(inLabel);
        ioPanel.add(inputField);
        ioPanel.add(outLabel);
        ioPanel.add(resultField);

        // 3. Bottom Panel - GridLayout(2, 1) holding Buttons & Status
        actionPanel = new Panel(new GridLayout(2, 1, 5, 5));

        Panel buttonRow = new Panel(new GridLayout(1, 2, 10, 10));
        calcBtn = new Button("Calculate");
        clearBtn = new Button("Clear");
        buttonRow.add(calcBtn);
        buttonRow.add(clearBtn);

        statusLabel = new Label("  Select category, enter value, and click Calculate.");

        actionPanel.add(buttonRow);
        actionPanel.add(statusLabel);

        // Add all GridLayout panels to Frame
        add(selectionPanel, BorderLayout.NORTH);
        add(ioPanel, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);

        conversionCategory.addItemListener(this);
        calcBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private void loadDistanceChoices() {
        conversionChoice.removeAll();
        conversionChoice.add("Meter to Kilometer");
        conversionChoice.add("Kilometer to Meter");
        conversionChoice.add("Kilometer to Miles");
        conversionChoice.add("MM to Meters");
        conversionChoice.add("Centi-meters to Meters");
        conversionChoice.add("Meters to Centi-Meters");
    }

    private void loadWeightChoices() {
        conversionChoice.removeAll();
        conversionChoice.add("Gram to Kilo-gram");
        conversionChoice.add("Kilo-gram to Grams");
        conversionChoice.add("Kilo-gram to Pounds");
    }

    private void loadTemperatureChoices() {
        conversionChoice.removeAll();
        conversionChoice.add("Celsius to Fahrenheit");
        conversionChoice.add("Fahrenheit to Celsius");
    }

    public void itemStateChanged(ItemEvent e) {
        String cat = conversionCategory.getSelectedItem();

        if (cat.equals("Distance")) {
            loadDistanceChoices();
        } else if (cat.equals("Weight")) {
            loadWeightChoices();
        } else if (cat.equals("Temperature")) {
            loadTemperatureChoices();
        }

        inputField.setText("");
        resultField.setText("");
        statusLabel.setText("  Category switched to: " + cat);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearBtn) {
            inputField.setText("");
            resultField.setText("");
            statusLabel.setText("  Cleared.");
        } 
        else if (e.getSource() == calcBtn) {
            String text = inputField.getText().trim();
            if (text.equals("")) {
                statusLabel.setText("  Please enter a number first!");
                return;
            }

            try {
                double value = Double.parseDouble(text);
                String selected = conversionChoice.getSelectedItem();
                double result = 0;

                if (selected.equals("Meter to Kilometer")) {
                    result = value / 1000;
                } else if (selected.equals("Kilometer to Meter")) {
                    result = value * 1000;
                } else if (selected.equals("Kilometer to Miles")) {
                    result = value * 0.621371;
                } else if (selected.equals("MM to Meters")) {
                    result = value / 1000;
                } else if (selected.equals("Centi-meters to Meters")) {
                    result = value / 100;
                } else if (selected.equals("Meters to Centi-Meters")) {
                    result = value * 100;
                } else if (selected.equals("Gram to Kilo-gram")) {
                    result = value / 1000;
                } else if (selected.equals("Kilo-gram to Grams")) {
                    result = value * 1000;
                } else if (selected.equals("Kilo-gram to Pounds")) {
                    result = value * 2.20462;
                } else if (selected.equals("Celsius to Fahrenheit")) {
                    result = (value * 9 / 5) + 32;
                } else if (selected.equals("Fahrenheit to Celsius")) {
                    result = (value - 32) * 5 / 9;
                }

                resultField.setText(String.valueOf(result));
                statusLabel.setText("  Converted: " + selected);
            } catch (NumberFormatException ex) {
                statusLabel.setText("  Invalid number! Enter digits only.");
            }
        }
    }

    public static void main(String[] args) {
        new UnitConverter();
    }
}