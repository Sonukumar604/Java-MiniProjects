import java.awt.*;
import java.awt.event.*;

public class UnitConverter1 extends Frame implements ActionListener, ItemListener {

    Label catLabel, typeLabel, inLabel, outLabel, statusLabel;
    Choice categoryChoice, conversionChoice;
    TextField inputField, resultField;
    Button calcBtn, clearBtn;

    public UnitConverter1() {
        setTitle("Unit Converter");
        setSize(450, 350);
        setLayout(new GridLayout(6, 2, 10, 15));

        catLabel = new Label("Conversion Category:");
        categoryChoice = new Choice();
        categoryChoice.add("Distance");
        categoryChoice.add("Weight");
        categoryChoice.add("Temperature");

        typeLabel = new Label("Select Conversion:");
        conversionChoice = new Choice();
        conversionChoice.add("Meter to Kilometer");
        conversionChoice.add("Kilometer to Meter");
        conversionChoice.add("Kilometer to Miles");

        inLabel = new Label("Input Value:");
        inputField = new TextField();

        outLabel = new Label("Converted Result:");
        resultField = new TextField();
        resultField.setEditable(false);

        calcBtn = new Button("Calculate");
        clearBtn = new Button("Clear");

        statusLabel = new Label("Enter a value and click Calculate");

        add(catLabel);
        add(categoryChoice);

        add(typeLabel);
        add(conversionChoice);

        add(inLabel);
        add(inputField);

        add(outLabel);
        add(resultField);

        add(calcBtn);
        add(clearBtn);

        add(statusLabel);

        categoryChoice.addItemListener(this);
        calcBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        String cat = categoryChoice.getSelectedItem();
        conversionChoice.removeAll();

        if (cat.equals("Distance")) {
            conversionChoice.add("Meter to Kilometer");
            conversionChoice.add("Kilometer to Meter");
            conversionChoice.add("Kilometer to Miles");
        } else if (cat.equals("Weight")) {
            conversionChoice.add("Gram to Kilogram");
            conversionChoice.add("Kilogram to Gram");
            conversionChoice.add("Kilogram to Pounds");
        } else if (cat.equals("Temperature")) {
            conversionChoice.add("Celsius to Fahrenheit");
            conversionChoice.add("Fahrenheit to Celsius");
        }

        resultField.setText("");
        statusLabel.setText("Category: " + cat);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearBtn) {
            inputField.setText("");
            resultField.setText("");
            statusLabel.setText("Cleared");
        } 
        else if (e.getSource() == calcBtn) {
            String text = inputField.getText();

            if (text.equals("")) {
                statusLabel.setText("Enter a number first!");
            } else {
                double val = Double.parseDouble(text);
                String type = conversionChoice.getSelectedItem();
                double ans = 0;

                if (type.equals("Meter to Kilometer")) {
                    ans = val / 1000;
                } else if (type.equals("Kilometer to Meter")) {
                    ans = val * 1000;
                } else if (type.equals("Kilometer to Miles")) {
                    ans = val * 0.621;
                } else if (type.equals("Gram to Kilogram")) {
                    ans = val / 1000;
                } else if (type.equals("Kilogram to Gram")) {
                    ans = val * 1000;
                } else if (type.equals("Kilogram to Pounds")) {
                    ans = val * 2.204;
                } else if (type.equals("Celsius to Fahrenheit")) {
                    ans = (val * 9 / 5) + 32;
                } else if (type.equals("Fahrenheit to Celsius")) {
                    ans = (val - 32) * 5 / 9;
                }

                resultField.setText(String.valueOf(ans));
                statusLabel.setText("Converted!");
            }
        }
    }

    public static void main(String[] args) {
        new UnitConverter1();
    }
}