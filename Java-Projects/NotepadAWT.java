import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;
import java.io.*;
import java.util.Stack;

public class NotepadAWT implements ActionListener, ItemListener, TextListener {

    Frame frame;
    TextArea textArea;
    MenuBar menuBar;
    Menu fileMenu, editMenu, formatMenu, colorMenu;
    MenuItem newItem, openItem, saveItem, saveAsItem, exitItem;
    MenuItem undoItem, redoItem, cutItem, copyItem, pasteItem, selectAllItem;
    CheckboxMenuItem wordWrapItem;
    Menu fontMenu, fontSizeMenu;
    MenuItem fontArial, fontConsolas, fontTimes;
    MenuItem size12, size16, size20, size24;

    Menu fgColorMenu, bgColorMenu;
    MenuItem fgBlack, fgWhite, fgRed, fgBlue, fgGreen;
    MenuItem bgWhite, bgBlack, bgLightGray, bgYellow;

    File currentFile = null;
    String currentFont = "Consolas";
    int currentFontSize = 16;

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();
    String lastSavedState = "";
    boolean isUndoOrRedo = false;

    public NotepadAWT() {
        frame = new Frame("Untitled - Notepad");
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        textArea = new TextArea("", 0, 0, TextArea.SCROLLBARS_BOTH);
        textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        textArea.addTextListener(this);
        frame.add(textArea, BorderLayout.CENTER);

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
        String currentText = textArea.getText();
        int caretPos = textArea.getCaretPosition();
        Font f = textArea.getFont();
        Color fg = textArea.getForeground();
        Color bg = textArea.getBackground();

        frame.remove(textArea);

        int scrollbars = wrap ? TextArea.SCROLLBARS_VERTICAL_ONLY : TextArea.SCROLLBARS_BOTH;
        textArea = new TextArea(currentText, 0, 0, scrollbars);
        textArea.setFont(f);
        textArea.setForeground(fg);
        textArea.setBackground(bg);
        textArea.setCaretPosition(caretPos);
        textArea.addTextListener(this);

        frame.add(textArea, BorderLayout.CENTER);
        frame.validate();
    }

    @Override
    public void textValueChanged(TextEvent te) {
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
            copyToClipboard();
            textArea.replaceRange("", textArea.getSelectionStart(), textArea.getSelectionEnd());
        } else if (src == copyItem) {
            copyToClipboard();
        } else if (src == pasteItem) {
            pasteFromClipboard();
        } else if (src == selectAllItem) {
            textArea.selectAll();
        } else if (src == fontArial || src == fontConsolas || src == fontTimes) {
            currentFont = ae.getActionCommand();
            textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        } else if (src == size12 || src == size16 || src == size20 || src == size24) {
            currentFontSize = Integer.parseInt(ae.getActionCommand());
            textArea.setFont(new Font(currentFont, Font.PLAIN, currentFontSize));
        } else if (src == fgBlack) {
            textArea.setForeground(Color.BLACK);
        } else if (src == fgWhite) {
            textArea.setForeground(Color.WHITE);
        } else if (src == fgRed) {
            textArea.setForeground(Color.RED);
        } else if (src == fgBlue) {
            textArea.setForeground(Color.BLUE);
        } else if (src == fgGreen) {
            textArea.setForeground(new Color(0, 128, 0));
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

    private void copyToClipboard() {
        String selected = textArea.getSelectedText();
        if (selected != null && !selected.isEmpty()) {
            StringSelection selection = new StringSelection(selected);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        }
    }

    private void pasteFromClipboard() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            if (clipboard.isDataFlavorAvailable(DataFlavor.stringFlavor)) {
                String data = (String) clipboard.getData(DataFlavor.stringFlavor);
                textArea.replaceRange(data, textArea.getSelectionStart(), textArea.getSelectionEnd());
            }
        } catch (Exception ex) {
            showMessage("Clipboard Error", "Could not paste text: " + ex.getMessage());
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