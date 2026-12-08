import java.awt.*;
import java.awt.event.*;

public class AnonymousAdapterExample extends Frame {
    private String message = "Press a mouse button inside the window.";

    public AnonymousAdapterExample() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                message = "Mouse button pressed at (" + e.getX() + ", " + e.getY() + ")";
                repaint();
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setSize(340, 160);
        setTitle("Anonymous Adapter Example");
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        g.drawString(message, 20, 85);
    }

    public static void main(String[] args) {
        new AnonymousAdapterExample();
    }
}
