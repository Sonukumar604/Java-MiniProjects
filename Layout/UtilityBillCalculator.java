import java.awt.Button;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dialog;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.DecimalFormat;

public class UtilityBillCalculator extends Frame implements ActionListener, ItemListener {

    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    private TextField nameField;
    private TextField numberField;
    private Choice utilityChoice;
    private Choice connectionChoice;
    private TextField consumptionField;
    private Label tariffLabel;

    private Button calculateButton;
    private Button clearButton;
    private Button newButton;

    private TextField chargeField;
    private TextField fixedField;
    private TextField taxField;
    private TextField totalField;
    private Label statusLabel;

    public UtilityBillCalculator() {
        setTitle("Utility Bill Calculator");
        setSize(820, 600);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);
        setBackground(new Color(238, 243, 249));

        createMenuBar();
        createInterface();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        Menu billingMenu = new Menu("Billing");
        Menu helpMenu = new Menu("Help");

        MenuItem exitItem = new MenuItem("Exit");
        MenuItem calculateItem = new MenuItem("Calculate Bill");
        MenuItem clearItem = new MenuItem("Clear Fields");
        MenuItem newItem = new MenuItem("New Consumer");
        MenuItem aboutItem = new MenuItem("About");

        exitItem.addActionListener(this);
        calculateItem.addActionListener(this);
        clearItem.addActionListener(this);
        newItem.addActionListener(this);
        aboutItem.addActionListener(this);

        fileMenu.add(exitItem);
        billingMenu.add(calculateItem);
        billingMenu.add(clearItem);
        billingMenu.add(newItem);
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(billingMenu);
        menuBar.add(helpMenu);

        setMenuBar(menuBar);
    }

    private void createInterface() {
        GridBagConstraints gbc = new GridBagConstraints();

        Label titleLabel = new Label("UTILITY BILL CALCULATOR", Label.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setForeground(new Color(25, 65, 110));
        addToGrid(this, titleLabel, 0, 0, 2, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(14, 16, 10, 16));

        // Left Panel: Consumer Details
        Panel inputPanel = new Panel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        addSectionHeading(inputPanel, "Consumer Details", 0);

        nameField = new TextField(20);
        numberField = new TextField(20);

        utilityChoice = new Choice();
        utilityChoice.add("Electricity");
        utilityChoice.add("Water");
        utilityChoice.add("Gas");

        connectionChoice = new Choice();
        consumptionField = new TextField(20);

        addField(inputPanel, "Consumer Name:", nameField, 1);
        addField(inputPanel, "Consumer Number:", numberField, 2);
        addField(inputPanel, "Utility Type:", utilityChoice, 3);
        addField(inputPanel, "Connection Type:", connectionChoice, 4);
        addField(inputPanel, "Consumption:", consumptionField, 5);

        utilityChoice.addItemListener(this);
        connectionChoice.addItemListener(this);

        tariffLabel = new Label("", Label.LEFT);
        
        tariffLabel.setFont(new Font("Arial", Font.BOLD, 12));
        tariffLabel.setForeground(new Color(25, 65, 110));
        addToGrid(inputPanel, tariffLabel, 0, 6, 2, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.WEST,
                new Insets(10, 14, 14, 14));

        addToGrid(this, inputPanel, 0, 1, 1, 1, 0.55, 1.0,
                GridBagConstraints.BOTH, GridBagConstraints.NORTH,
                new Insets(6, 16, 8, 8));

        // Action Buttons Panel
        Panel buttonPanel = new Panel(new GridBagLayout());
        buttonPanel.setBackground(new Color(238, 243, 249));

        calculateButton = new Button("Calculate Bill");
        clearButton = new Button("Clear Fields");
        newButton = new Button("New Consumer");

        calculateButton.setBackground(new Color(35, 105, 170));
        calculateButton.setForeground(Color.WHITE);

        clearButton.setBackground(new Color(90, 105, 120));
        clearButton.setForeground(Color.WHITE);

        newButton.setBackground(new Color(35, 135, 105));
        newButton.setForeground(Color.WHITE);

        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);
        newButton.addActionListener(this);

        addToGrid(buttonPanel, calculateButton, 0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 4, 4, 4));
        addToGrid(buttonPanel, clearButton, 1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 4, 4, 4));
        addToGrid(buttonPanel, newButton, 2, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 4, 4, 4));

        addToGrid(this, buttonPanel, 0, 2, 2, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 16, 8, 16));

        // Right Panel: Bill Summary
        Panel outputPanel = new Panel(new GridBagLayout());
        outputPanel.setBackground(Color.WHITE);
        addSectionHeading(outputPanel, "Bill Summary", 0);

        chargeField = createOutputField();
        fixedField = createOutputField();
        taxField = createOutputField();
        totalField = createOutputField();

        totalField.setFont(new Font("Arial", Font.BOLD, 14));
        totalField.setForeground(new Color(25, 110, 60));

        addField(outputPanel, "Consumption Charges:", chargeField, 1);
        addField(outputPanel, "Fixed Charges:", fixedField, 2);
        addField(outputPanel, "Duty / Tax:", taxField, 3);
        addField(outputPanel, "Total Bill:", totalField, 4);

        addToGrid(this, outputPanel, 1, 1, 1, 1, 0.45, 1.0,
                GridBagConstraints.BOTH, GridBagConstraints.NORTH,
                new Insets(6, 8, 8, 16));

        // Status Bar
        statusLabel = new Label("Ready. Enter consumer details to calculate the bill.", Label.LEFT);
        statusLabel.setForeground(new Color(60, 80, 120));
        addToGrid(this, statusLabel, 0, 3, 2, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.WEST,
                new Insets(4, 16, 12, 16));

        updateConnectionTypes();
        updateTariffInformation();
    }

    private void addSectionHeading(Panel panel, String text, int row) {
        Label heading = new Label(text);
        heading.setFont(new Font("Arial", Font.BOLD, 15));
        heading.setForeground(new Color(25, 65, 110));
        addToGrid(panel, heading, 0, row, 2, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.WEST,
                new Insets(12, 14, 10, 14));
    }

    private void addField(Panel panel, String labelText, Component comp, int row) {
        Label label = new Label(labelText);
        addToGrid(panel, label, 0, row, 1, 1, 0.0, 0.0,
                GridBagConstraints.NONE, GridBagConstraints.WEST,
                new Insets(6, 14, 6, 8));
        addToGrid(panel, comp, 1, row, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.WEST,
                new Insets(6, 8, 6, 14));
    }

    private TextField createOutputField() {
        TextField field = new TextField(18);
        field.setEditable(false);
        field.setBackground(new Color(242, 246, 250));
        return field;
    }

    private void addToGrid(Container container, Component comp, int gridx, int gridy,
                           int gridwidth, int gridheight, double weightx, double weighty,
                           int fill, int anchor, Insets insets) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        gbc.gridwidth = gridwidth;
        gbc.gridheight = gridheight;
        gbc.weightx = weightx;
        gbc.weighty = weighty;
        gbc.fill = fill;
        gbc.anchor = anchor;
        gbc.insets = insets;
        container.add(comp, gbc);
    }

    private void updateConnectionTypes() {
        connectionChoice.removeAll();
        String utility = utilityChoice.getSelectedItem();

        if ("Electricity".equals(utility)) {
            connectionChoice.add("Domestic");
            connectionChoice.add("Commercial");
            connectionChoice.add("Industrial");
        } else if ("Water".equals(utility)) {
            connectionChoice.add("Domestic");
            connectionChoice.add("Commercial");
        } else if ("Gas".equals(utility)) {
            connectionChoice.add("Domestic");
            connectionChoice.add("Commercial");
        }
    }

    private void updateTariffInformation() {
        if (tariffLabel == null) {
            return;
        }
        String utility = utilityChoice.getSelectedItem();
        String connection = connectionChoice.getSelectedItem();

        if ("Electricity".equals(utility)) {
            if ("Domestic".equals(connection)) {
                tariffLabel.setText("Domestic: Slab rates Rs.2 / 3 / 5 / 7 per unit");
            } else if ("Commercial".equals(connection)) {
                tariffLabel.setText("Commercial: Slab rates Rs.5 / 6 / 8 / 10 per unit");
            } else {
                tariffLabel.setText("Industrial: Flat Rs.9 per unit");
            }
        } else if ("Water".equals(utility)) {
            if ("Domestic".equals(connection)) {
                tariffLabel.setText("Domestic: Slab rates Rs.5 / 8 / 12 per KL");
            } else {
                tariffLabel.setText("Commercial: Slab rates Rs.15 / 20 / 25 per KL");
            }
        } else if ("Gas".equals(utility)) {
            if ("Domestic".equals(connection)) {
                tariffLabel.setText("Domestic: Rs.30 per unit up to 10, then Rs.40");
            } else {
                tariffLabel.setText("Commercial: Rs.50 per unit up to 10, then Rs.65");
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() != ItemEvent.SELECTED) {
            return;
        }
        if (e.getSource() == utilityChoice) {
            updateConnectionTypes();
        }
        updateTariffInformation();
        clearResults();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ("Calculate Bill".equals(command)) {
            calculateBill();
        } else if ("Clear Fields".equals(command)) {
            clearResults();
        } else if ("New Consumer".equals(command)) {
            clearAllFields();
            nameField.requestFocus();
        } else if ("Exit".equals(command)) {
            dispose();
        } else if ("About".equals(command)) {
            showAboutDialog();
        }
    }

    private void calculateBill() {
        String name = nameField.getText().trim();
        String number = numberField.getText().trim();
        String consumptionText = consumptionField.getText().trim();

        if (name.isEmpty()) {
            showError("Please enter consumer name.");
            nameField.requestFocus();
            return;
        }
        if (number.isEmpty()) {
            showError("Please enter consumer number.");
            numberField.requestFocus();
            return;
        }
        if (consumptionText.isEmpty()) {
            showError("Please enter consumption.");
            consumptionField.requestFocus();
            return;
        }

        try {
            double units = Double.parseDouble(consumptionText);
            if (Double.isNaN(units) || Double.isInfinite(units) || units < 0) {
                showError("Consumption must be a valid non-negative number.");
                consumptionField.requestFocus();
                return;
            }

            String utility = utilityChoice.getSelectedItem();
            String connection = connectionChoice.getSelectedItem();

            double charge = 0.0;
            double fixed = 0.0;
            double tax = 0.0;

            if ("Electricity".equals(utility)) {
                if ("Domestic".equals(connection)) {
                    charge = calculateSlabBill(units, 100.0, 2.0, 100.0, 3.0, 100.0, 5.0, 7.0);
                    fixed = 50.0;
                } else if ("Commercial".equals(connection)) {
                    charge = calculateSlabBill(units, 100.0, 5.0, 100.0, 6.0, 100.0, 8.0, 10.0);
                    fixed = 150.0;
                } else if ("Industrial".equals(connection)) {
                    charge = units * 9.0;
                    fixed = 300.0;
                    tax = (charge + fixed) * 0.08;
                }
            } else if ("Water".equals(utility)) {
                if ("Domestic".equals(connection)) {
                    charge = calculateSlabBill(units, 10.0, 5.0, 10.0, 8.0, 10.0, 12.0, 12.0);
                    fixed = 50.0;
                } else if ("Commercial".equals(connection)) {
                    charge = calculateSlabBill(units, 10.0, 15.0, 10.0, 20.0, 10.0, 25.0, 25.0);
                    fixed = 200.0;
                    tax = (charge + fixed) * 0.05;
                }
            } else if ("Gas".equals(utility)) {
                if ("Domestic".equals(connection)) {
                    charge = calculateSlabBill(units, 10.0, 30.0, 0.0, 0.0, 0.0, 0.0, 40.0);
                    fixed = 75.0;
                } else if ("Commercial".equals(connection)) {
                    charge = calculateSlabBill(units, 10.0, 50.0, 0.0, 0.0, 0.0, 0.0, 65.0);
                    fixed = 250.0;
                    tax = (charge + fixed) * 0.05;
                }
            }

            if (tax == 0.0) {
                tax = (charge + fixed) * 0.05;
            }

            double total = charge + fixed + tax;

            chargeField.setText("Rs. " + df.format(charge));
            fixedField.setText("Rs. " + df.format(fixed));
            taxField.setText("Rs. " + df.format(tax));
            totalField.setText("Rs. " + df.format(total));

            statusLabel.setText("Bill calculated successfully for " + name + " (Consumer No: " + number + ").");
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric consumption value.");
            consumptionField.requestFocus();
        }
    }

    private double calculateSlabBill(double units, double slab1Limit, double slab1Rate,
                                     double slab2Limit, double slab2Rate,
                                     double slab3Limit, double slab3Rate, double aboveRate) {
        double remaining = units;
        double amount = 0.0;

        double s1 = Math.min(remaining, slab1Limit);
        amount += s1 * slab1Rate;
        remaining -= s1;

        double s2 = Math.min(remaining, slab2Limit);
        amount += s2 * slab2Rate;
        remaining -= s2;

        double s3 = Math.min(remaining, slab3Limit);
        amount += s3 * slab3Rate;
        remaining -= s3;

        amount += remaining * aboveRate;
        return amount;
    }

    private void clearResults() {
        chargeField.setText("");
        fixedField.setText("");
        taxField.setText("");
        totalField.setText("");
    }

    private void clearAllFields() {
        nameField.setText("");
        numberField.setText("");
        consumptionField.setText("");
        clearResults();
        statusLabel.setText("Fields cleared. Ready for a new bill.");
        nameField.requestFocus();
    }

    private void showError(String message) {
        Dialog dialog = new Dialog(this, "Input Error", true);
        dialog.setLayout(new GridBagLayout());
        dialog.setSize(360, 150);
        dialog.setLocationRelativeTo(this);

        Label msgLabel = new Label(message, Label.CENTER);
        Button okButton = new Button("OK");
        okButton.addActionListener(e -> dialog.dispose());

        addToGrid(dialog, msgLabel, 0, 0, 1, 1, 1.0, 1.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(16, 16, 10, 16));
        addToGrid(dialog, okButton, 0, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.NONE, GridBagConstraints.CENTER,
                new Insets(6, 16, 16, 16));

        dialog.setVisible(true);
    }

    private void showAboutDialog() {
        Dialog dialog = new Dialog(this, "About Utility Bill Calculator", true);
        dialog.setLayout(new GridBagLayout());
        dialog.setSize(380, 220);
        dialog.setLocationRelativeTo(this);

        Label header = new Label("UTILITY BILL CALCULATOR", Label.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 16));

        Label line1 = new Label("A Java AWT based billing application.", Label.CENTER);
        Label line2 = new Label("Supports Electricity, Water and Gas bills.", Label.CENTER);
        Label line3 = new Label("Developed as a Java practical project.", Label.CENTER);

        Button closeButton = new Button("Close");
        closeButton.addActionListener(e -> dialog.dispose());

        addToGrid(dialog, header, 0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(14, 16, 8, 16));
        addToGrid(dialog, line1, 0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 16, 4, 16));
        addToGrid(dialog, line2, 0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 16, 4, 16));
        addToGrid(dialog, line3, 0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.HORIZONTAL, GridBagConstraints.CENTER,
                new Insets(4, 16, 10, 16));
        addToGrid(dialog, closeButton, 0, 4, 1, 1, 0.0, 0.0,
                GridBagConstraints.NONE, GridBagConstraints.CENTER,
                new Insets(6, 16, 14, 16));

        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        new UtilityBillCalculator();
    }
}