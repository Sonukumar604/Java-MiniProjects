import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;
import java.io.*;
import java.util.Stack;
import javax.swing.*;
import javax.swing.event.*;

public class NotepadAWT implements ActionListener, ItemListener, DocumentListener {

    Frame frame;
    JTextArea textArea;
    JScrollPane scrollPane;
    MenuBar menuBar;
    Menu fileMenu, editMenu, formatMenu, colorMenu;
    MenuItem newItem, openItem, saveItem, saveAsItem, exitItem;
    MenuItem undoItem, redoItem, cutItem, copyItem, pasteItem, selectAllItem;
    CheckboxMenuItem wordWrapItem;
    Menu fontMenu, fontSizeMenu;
    MenuItem fontArial, fontConsolas, fontTimes, customFontItem;
    MenuItem size12, size16, size20, size24;

    Menu fgColorMenu, bgColorMenu;
    MenuItem fgBlack, fgWhite, fgRed, fgBlue, fgGreen;
    MenuItem bgWhite, bgBlack, bgLightGray, bgYellow;

    File currentFile = null;
    String currentFont = "Consolas";
    int currentFontStyle = Font.PLAIN;
    int currentFontSize = 16;

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();
    String lastSavedState = "";
    boolean isUndoOrRedo = false;

    public NotepadAWT() {
        frame = new Frame("Untitled - Notepad");
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setFont(new Font(currentFont, currentFontStyle, currentFontSize));
        textArea.getDocument().addDocumentListener(this);

        scrollPane = new JScrollPane(textArea);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        frame.add(scrollPane, BorderLayout.CENTER);

        createMenuBar();
        frame.setMenuBar(menuBar);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        frame.setVisible(true);
    }

    private void createMenuBar() {
        menuBar = new MenuBar();

        fileMenu = new Menu("File");
        newItem = createMenuItem("New", fileMenu);
        openItem = createMenuItem("Open", fileMenu);
        saveItem = createMenuItem("Save", fileMenu);
        saveAsItem = createMenuItem("Save As", fileMenu);
        fileMenu.addSeparator();
        exitItem = createMenuItem("Exit", fileMenu);
        menuBar.add(fileMenu);

        editMenu = new Menu("Edit");
        undoItem = createMenuItem("Undo", editMenu);
        redoItem = createMenuItem("Redo", editMenu);
        editMenu.addSeparator();
        cutItem = createMenuItem("Cut", editMenu);
        copyItem = createMenuItem("Copy", editMenu);
        pasteItem = createMenuItem("Paste", editMenu);
        editMenu.addSeparator();
        selectAllItem = createMenuItem("Select All", editMenu);
        menuBar.add(editMenu);

        formatMenu = new Menu("Format");
        wordWrapItem = new CheckboxMenuItem("Word Wrap", false);
        wordWrapItem.addItemListener(this);
        formatMenu.add(wordWrapItem);

        fontMenu = new Menu("Font");
        fontArial = createMenuItem("Arial", fontMenu);
        fontConsolas = createMenuItem("Consolas", fontMenu);
        fontTimes = createMenuItem("Times New Roman", fontMenu);
        fontMenu.addSeparator();
        customFontItem = createMenuItem("More Fonts...", fontMenu);
        formatMenu.add(fontMenu);

        fontSizeMenu = new Menu("Font Size");
        size12 = createMenuItem("12", fontSizeMenu);
        size16 = createMenuItem("16", fontSizeMenu);
        size20 = createMenuItem("20", fontSizeMenu);
        size24 = createMenuItem("24", fontSizeMenu);
        formatMenu.add(fontSizeMenu);
        menuBar.add(formatMenu);

        colorMenu = new Menu("Color");

        fgColorMenu = new Menu("Foreground Color");
        fgBlack = createMenuItem("Black", fgColorMenu);
        fgWhite = createMenuItem("White", fgColorMenu);
        fgRed = createMenuItem("Red", fgColorMenu);
        fgBlue = createMenuItem("Blue", fgColorMenu);
        fgGreen = createMenuItem("Green", fgColorMenu);
        colorMenu.add(fgColorMenu);

        bgColorMenu = new Menu("Background Color");
        bgWhite = createMenuItem("White", bgColorMenu);
        bgBlack = createMenuItem("Black", bgColorMenu);
        bgLightGray = createMenuItem("Light Gray", bgColorMenu);
        bgYellow = createMenuItem("Cream / Yellow", bgColorMenu);
        colorMenu.add(bgColorMenu);

        menuBar.add(colorMenu);
    }

    private MenuItem createMenuItem(String title, Menu parent) {
        MenuItem item = new MenuItem(title);
        item.addActionListener(this);
        parent.add(item);
        return item;
    }

    @Override
    public void itemStateChanged(ItemEvent ie) {
        if (ie.getSource() == wordWrapItem) {
            toggleWordWrap(wordWrapItem.getState());
        }
    }

    private void toggleWordWrap(boolean wrap) {
        textArea.setLineWrap(wrap);
        textArea.setWrapStyleWord(wrap);
    }

    private void recordTextChange() {
        if (!isUndoOrRedo) {
            String currentText = textArea.getText();
            if (!currentText.equals(lastSavedState)) {
                undoStack.push(lastSavedState);
                lastSavedState = currentText;
                redoStack.clear();
            }
        }
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        recordTextChange();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        recordTextChange();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        recordTextChange();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();

        if (src == newItem) {
            isUndoOrRedo = true;
            textArea.setText("");
            isUndoOrRedo = false;
            currentFile = null;
            undoStack.clear();
            redoStack.clear();
            lastSavedState = "";
            frame.setTitle("Untitled - Notepad");
        } else if (src == openItem) {
            openFile();
        } else if (src == saveItem) {
            saveFile();
        } else if (src == saveAsItem) {
            saveFileAs();
        } else if (src == exitItem) {
            System.exit(0);
        } else if (src == undoItem) {
            if (!undoStack.isEmpty()) {
                isUndoOrRedo = true;
                redoStack.push(textArea.getText());
                String prev = undoStack.pop();
                textArea.setText(prev);
                lastSavedState = prev;
                isUndoOrRedo = false;
            }
        } else if (src == redoItem) {
            if (!redoStack.isEmpty()) {
                isUndoOrRedo = true;
                undoStack.push(textArea.getText());
                String next = redoStack.pop();
                textArea.setText(next);
                lastSavedState = next;
                isUndoOrRedo = false;
            }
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
            applyFont();
        } else if (src == customFontItem) {
            chooseFontSwing();
        } else if (src == size12 || src == size16 || src == size20 || src == size24) {
            currentFontSize = Integer.parseInt(ae.getActionCommand());
            applyFont();
        } else if (src == fgBlack) {
            textArea.setForeground(Color.BLACK);
            textArea.setCaretColor(Color.BLACK);
        } else if (src == fgWhite) {
            textArea.setForeground(Color.WHITE);
            textArea.setCaretColor(Color.WHITE);
        } else if (src == fgRed) {
            textArea.setForeground(Color.RED);
            textArea.setCaretColor(Color.RED);
        } else if (src == fgBlue) {
            textArea.setForeground(Color.BLUE);
            textArea.setCaretColor(Color.BLUE);
        } else if (src == fgGreen) {
            Color darkGreen = new Color(0, 128, 0);
            textArea.setForeground(darkGreen);
            textArea.setCaretColor(darkGreen);
        } else if (src == bgWhite) {
            textArea.setBackground(Color.WHITE);
        } else if (src == bgBlack) {
            textArea.setBackground(Color.BLACK);
        } else if (src == bgLightGray) {
            textArea.setBackground(Color.LIGHT_GRAY);
        } else if (src == bgYellow) {
            textArea.setBackground(new Color(255, 255, 224));
        }
    }

    private void applyFont() {
        Font updatedFont = new Font(currentFont, currentFontStyle, currentFontSize);
        textArea.setFont(updatedFont);
        textArea.repaint();
    }

    private void chooseFontSwing() {
        String[] fonts = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        String[] styles = {"Plain", "Bold", "Italic", "Bold Italic"};
        Integer[] sizes = {10, 12, 14, 16, 18, 20, 22, 24, 28, 32, 36, 48};

        JComboBox<String> fontBox = new JComboBox<>(fonts);
        fontBox.setSelectedItem(currentFont);

        JComboBox<String> styleBox = new JComboBox<>(styles);
        styleBox.setSelectedIndex(currentFontStyle);

        JComboBox<Integer> sizeBox = new JComboBox<>(sizes);
        sizeBox.setEditable(true);
        sizeBox.setSelectedItem(currentFontSize);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Font Family:"));
        panel.add(fontBox);
        panel.add(new JLabel("Font Style:"));
        panel.add(styleBox);
        panel.add(new JLabel("Font Size:"));
        panel.add(sizeBox);

        int option = JOptionPane.showConfirmDialog(frame, panel, "Select Font", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option == JOptionPane.OK_OPTION) {
            currentFont = (String) fontBox.getSelectedItem();
            currentFontStyle = styleBox.getSelectedIndex();
            try {
                currentFontSize = Integer.parseInt(sizeBox.getSelectedItem().toString().trim());
            } catch (NumberFormatException e) {
                currentFontSize = 16;
            }
            applyFont();
        }
    }

    private void openFile() {
        FileDialog fd = new FileDialog(frame, "Open File", FileDialog.LOAD);
        fd.setVisible(true);

        String dir = fd.getDirectory();
        String fileName = fd.getFile();

        if (dir != null && fileName != null) {
            File file = new File(dir, fileName);
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    content.append(line).append("\n");
                }
                isUndoOrRedo = true;
                textArea.setText(content.toString());
                isUndoOrRedo = false;

                currentFile = file;
                undoStack.clear();
                redoStack.clear();
                lastSavedState = textArea.getText();
                frame.setTitle(file.getName() + " - Notepad");
            } catch (IOException ex) {
                showMessage("Error", "Error opening file: " + ex.getMessage());
            }
        }
    }

    private void saveFile() {
        if (currentFile != null) {
            writeToFile(currentFile);
        } else {
            saveFileAs();
        }
    }

    private void saveFileAs() {
        FileDialog fd = new FileDialog(frame, "Save As", FileDialog.SAVE);
        fd.setVisible(true);

        String dir = fd.getDirectory();
        String fileName = fd.getFile();

        if (dir != null && fileName != null) {
            File file = new File(dir, fileName);
            writeToFile(file);
        }
    }

    private void writeToFile(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(textArea.getText());
            currentFile = file;
            frame.setTitle(file.getName() + " - Notepad");
        } catch (IOException ex) {
            showMessage("Error", "Error saving file: " + ex.getMessage());
        }
    }

    private void showMessage(String title, String message) {
        Dialog d = new Dialog(frame, title, true);
        d.setLayout(new BorderLayout(10, 10));
        d.add(new Label(message, Label.CENTER), BorderLayout.CENTER);

        Button okBtn = new Button("OK");
        okBtn.addActionListener(e -> d.dispose());
        Panel btnPanel = new Panel();
        btnPanel.add(okBtn);
        d.add(btnPanel, BorderLayout.SOUTH);

        d.setSize(320, 130);
        d.setLocationRelativeTo(frame);
        d.setVisible(true);
    }

    public static void main(String[] args) {
        new NotepadAWT();
    }
}