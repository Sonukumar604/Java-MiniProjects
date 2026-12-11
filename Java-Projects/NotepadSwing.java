import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.undo.UndoManager;

public class NotepadSwing implements ActionListener {

    JFrame frame;
    JTextArea textArea;
    JScrollPane scrollPane;
    JMenuBar menuBar;
    JMenu fileMenu, editMenu, formatMenu, colorMenu;
    JMenuItem newItem, openItem, saveItem, exitItem;
    JMenuItem undoItem, redoItem, cutItem, copyItem, pasteItem, selectAllItem;
    JCheckBoxMenuItem wordWrapItem;
    JMenu fontMenu, fontSizeMenu;
    JMenuItem fontArial, fontConsolas, fontTimes;
    JMenuItem size12, size16, size20, size24;

    JMenuItem foregroundColorItem, backgroundColorItem;

    UndoManager undoManager = new UndoManager();
    String currentFont = "Consolas";
    int currentFontSize = 16;

    public NotepadSwing() {
        frame = new JFrame("Notepad");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        textArea.getDocument().addUndoableEditListener(e -> undoManager.addEdit(e.getEdit()));

        scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane);

        createMenuBar();
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }

    private void createMenuBar() {
        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        newItem = createMenuItem("New", fileMenu);
        openItem = createMenuItem("Open", fileMenu);
        saveItem = createMenuItem("Save", fileMenu);
        fileMenu.addSeparator();
        exitItem = createMenuItem("Exit", fileMenu);
        menuBar.add(fileMenu);

   
        editMenu = new JMenu("Edit");
        undoItem = createMenuItem("Undo", editMenu);
        redoItem = createMenuItem("Redo", editMenu);
        editMenu.addSeparator();
        cutItem = createMenuItem("Cut", editMenu);
        copyItem = createMenuItem("Copy", editMenu);
        pasteItem = createMenuItem("Paste", editMenu);
        editMenu.addSeparator();
        selectAllItem = createMenuItem("Select All", editMenu);
        menuBar.add(editMenu);

        formatMenu = new JMenu("Format");
        wordWrapItem = new JCheckBoxMenuItem("Word Wrap");
        wordWrapItem.addActionListener(e -> wordWrap());
        formatMenu.add(wordWrapItem);

        fontMenu = new JMenu("Font");
        fontArial = createMenuItem("Arial", fontMenu);
        fontConsolas = createMenuItem("Consolas", fontMenu);
        fontTimes = createMenuItem("Times New Roman", fontMenu);
        formatMenu.add(fontMenu);

        fontSizeMenu = new JMenu("Font Size");
        size12 = createMenuItem("12", fontSizeMenu);
        size16 = createMenuItem("16", fontSizeMenu);
        size20 = createMenuItem("20", fontSizeMenu);
        size24 = createMenuItem("24", fontSizeMenu);
        formatMenu.add(fontSizeMenu);
        menuBar.add(formatMenu);

        colorMenu = new JMenu("Color");
        foregroundColorItem = createMenuItem("Foreground Color", colorMenu);
        backgroundColorItem = createMenuItem("Background Color", colorMenu);
        menuBar.add(colorMenu);
    }

    private JMenuItem createMenuItem(String title, JMenu parent) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(this);
        parent.add(item);
        return item;
    }

    private void wordWrap() {
        boolean wrap = wordWrapItem.isSelected();
        textArea.setLineWrap(wrap);
        textArea.setWrapStyleWord(wrap);
    }

    
    private void changeForegroundColor() {
        Color chosenColor = JColorChooser.showDialog(
                frame,
                "Choose Foreground (Text) Color",
                textArea.getForeground()
        );
        if (chosenColor != null) {
            textArea.setForeground(chosenColor);
        }
    }

    private void changeBackgroundColor() {
        Color chosenColor = JColorChooser.showDialog(
                frame,
                "Choose Background Color",
                textArea.getBackground()
        );
        if (chosenColor != null) {
            textArea.setBackground(chosenColor);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();

        if (src == newItem) {
            textArea.setText("");
            frame.setTitle("Untitled - Notepad");
        } else if (src == openItem) {
            openFile();
        } else if (src == saveItem) {
            saveFile();
        } else if (src == exitItem) {
            System.exit(0);
        } else if (src == undoItem && undoManager.canUndo()) {
            undoManager.undo();
        } else if (src == redoItem && undoManager.canRedo()) {
            undoManager.redo();
        } else if (src == cutItem) {
            textArea.cut();
        } else if (src == copyItem) {
            textArea.copy();
        } else if (src == pasteItem) {
            textArea.paste();
        } else if (src == selectAllItem) {
            textArea.selectAll();
        } else if (src == fontArial || src == fontConsolas || src == fontTimes) {
            currentFont = ae.getActionCommand();
            textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        } else if (src == size12 || src == size16 || src == size20 || src == size24) {
            currentFontSize = Integer.parseInt(ae.getActionCommand());
            textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        } else if (src == foregroundColorItem) {
            changeForegroundColor();
        } else if (src == backgroundColorItem) {
            changeBackgroundColor();
        }
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                textArea.read(br, null);
                frame.setTitle(file.getName() + " - Notepad");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error opening file: " + ex.getMessage());
            }
        }
    }

    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                textArea.write(bw);
                frame.setTitle(file.getName() + " - Notepad");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving file: " + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NotepadSwing::new);
    }
}