import java.awt.*;
import java.awt.event.*;


public class UnitConverter extends Frame implements ActionListener {

    Label inLabel, outLabel, typeLabel, statusLabel;
    Choice conversionCategory;
    Choice conversionChoice;
    TextField inputField, resultField;
    Button calcBtn, clearBtn;

    public UnitConverter() {
        setTitle("Distance Unit Converter");
        setSize(450, 300);
        setLayout(new GridLayout(4, 2, 10, 15));

        typeLabel = new Label("Select Conversion:");
        conversionChoice = new Choice();
        conversionChoice.add("Meter to Kilometer");
        conversionChoice.add("Kilometer to Meter");
        conversionChoice.add("Kilometer to Miles");
        conversionChoice.add("MM to Meters");
        conversionChoice.add("Miles to MM");
        conversionChoice.add("Centi-meters to Meters");
        conversionChoice.add("Meters to Centi-Meters");
        conversionChoice.add("MM to Centi-Meter");
        conversionChoice.add("Gram to Kilo-gram");
        conversionChoice.add("Kilo-gram to Grams");
        
        inLabel = new Label("Input Value:");
        inputField = new TextField();

        outLabel = new Label("Converted Result:");
        resultField = new TextField();
        resultField.setEditable(false);

        calcBtn = new Button("Calculate");
        clearBtn = new Button("Clear");

        add(typeLabel);
        add(conversionChoice);
        add(conversionCategory);
        add(inLabel);
        add(inputField);
        add(outLabel);
        add(resultField);
        add(calcBtn);
        add(clearBtn);

        calcBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearBtn) {
            inputField.setText("");
            resultField.setText("");
        } 
        else if (e.getSource() == calcBtn) {
            double value = Double.parseDouble(inputField.getText());
            String selected = conversionChoice.getSelectedItem();
            double result = 0;

            if (selected.equals("Meter to Kilometer")) {
                result = value / 1000;
            } else if (selected.equals("Kilometer to Meter")) {
                result = value * 1000;
            } else if (selected.equals("Kilometers to Miles")) {
                result = value * 1000;
            } else if (selected.equals("Meters to Centi-Meters")) {
                result = value * 0.00220462;
            } else if (selected.equals("Centi-Meters to Meters")){
                result = value / 0.000621371;
            }
            resultField.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new UnitConverter();
    }
}