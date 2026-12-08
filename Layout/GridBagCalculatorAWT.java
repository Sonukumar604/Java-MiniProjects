
import java.awt.*;
import java.awt.event.*;

public class GridBagCalculatorAWT extends Frame implements ActionListener {
    TextField display;
    Button b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;
    Button bAdd, bSub, bMul, bDiv, bEq, bClr, bDot;

    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    public GridBagCalculatorAWT() {
        setTitle("AWT GridBag Calculator");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

       
        display = new TextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.gridheight = 1;
        add(display, gbc);

        
        gbc.gridwidth = 1;

       
        b7 = new Button("7");
        b8 = new Button("8");
        b9 = new Button("9");
        bDiv = new Button("/");

        b4 = new Button("4");
        b5 = new Button("5");
        b6 = new Button("6");
        bMul = new Button("*");

        b1 = new Button("1");
        b2 = new Button("2");
        b3 = new Button("3");
        bSub = new Button("-");

        bClr = new Button("C");
        b0 = new Button("0");
        bAdd = new Button("+");
        bEq = new Button("=");
        bDot = new Button(".");

        
        gbc.gridx = 0; gbc.gridy = 1; add(b7, gbc);
        gbc.gridx = 1; gbc.gridy = 1; add(b8, gbc);
        gbc.gridx = 2; gbc.gridy = 1; add(b9, gbc);
        gbc.gridx = 3; gbc.gridy = 1; add(bDiv, gbc);

        
        gbc.gridx = 0; gbc.gridy = 2; add(b4, gbc);
        gbc.gridx = 1; gbc.gridy = 2; add(b5, gbc);
        gbc.gridx = 2; gbc.gridy = 2; add(b6, gbc);
        gbc.gridx = 3; gbc.gridy = 2; add(bMul, gbc);

     
        gbc.gridx = 0; gbc.gridy = 3; add(b1, gbc);
        gbc.gridx = 1; gbc.gridy = 3; add(b2, gbc);
        gbc.gridx = 2; gbc.gridy = 3; add(b3, gbc);
        gbc.gridx = 3; gbc.gridy = 3; add(bSub, gbc);

        gbc.gridx = 0; gbc.gridy = 4; add(bClr, gbc);
        gbc.gridx = 1; gbc.gridy = 4; add(b0, gbc);
        gbc.gridx = 2; gbc.gridy = 4; add(bAdd, gbc);

        gbc.gridx = 3;
        gbc.gridy = 4;
        gbc.gridheight = 2;
        add(bEq, gbc);

       
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.gridheight = 1;
        add(bDot, gbc);

        
        b0.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        bAdd.addActionListener(this);
        bSub.addActionListener(this);
        bMul.addActionListener(this);
        bDiv.addActionListener(this);
        bEq.addActionListener(this);
        bClr.addActionListener(this);
        bDot.addActionListener(this);

        
        setSize(320, 420);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        
        if (s.equals("0") || s.equals("1") || s.equals("2") || s.equals("3") ||
            s.equals("4") || s.equals("5") || s.equals("6") || s.equals("7") ||
            s.equals("8") || s.equals("9") || s.equals(".")) {
            display.setText(display.getText() + s);
        }
        
        else if (s.equals("C")) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = "";
        }
       
        else if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
            num1 = Double.parseDouble(display.getText());
            operator = s;
            display.setText("");
        }
        
        else if (s.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            if (operator.equals("+")) {
                result = num1 + num2;
            } else if (operator.equals("-")) {
                result = num1 - num2;
            } else if (operator.equals("*")) {
                result = num1 * num2;
            } else if (operator.equals("/")) {
                result = num1 / num2;
            }

            display.setText(String.valueOf(result));
        }
    }

    public static void main(String[] args) {
        new GridBagCalculatorAWT();
    }
}