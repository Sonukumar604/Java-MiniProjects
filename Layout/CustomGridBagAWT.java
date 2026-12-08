package Layout;
import java.awt.*;
import java.awt.event.*;
public class CustomGridBagAWT extends Frame {
    public CustomGridBagAWT() {
        setTitle("GridBagLayout AWT Example");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        addButton("Btn 1", gbc, 0, 0, 2, 1);
        addButton("Btn 2", gbc, 2, 0, 2, 1);
        addButton("btn3", gbc, 0, 1, 1, 1);
        addButton("btn4", gbc, 1, 1, 1, 1);
        addButton("btn5", gbc, 2, 1, 1, 1);
        addButton("btn6", gbc, 3, 1, 1, 1);
        addButton("Btn 7", gbc, 0, 2, 3, 1);
        addButton("Btn 8", gbc, 0, 3, 3, 1);
        addButton("Btn 9", gbc, 3, 2, 1, 2);
        setSize(450, 300);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });
    }
    private void addButton(String label, GridBagConstraints gbc, int x, int y, int width, int height) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = width;
        gbc.gridheight = height;
        Button btn = new Button(label);
        add(btn, gbc);
    }
    public static void main(String[] args) {
        new CustomGridBagAWT();
    }
}
