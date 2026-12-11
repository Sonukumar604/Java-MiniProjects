import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Stack;
import javax.swing.*;
import javax.swing.event.*;

public class NotepadSwing implements ActionListener {
    JFrame window;
    JTextArea textArea;
    JScrollPane scrollpane;
    boolean wordWrapOn = false;
    JMenuBar menubar;
    JMenu filemenu, editmenu, formatmenu, colormenu;
    JMenuItem iNew, iOpen, iSave, iSaveAs, iExit;
    JMenuItem iUndo, iRedo, iWrap;
    JMenu iFontSize, iFontStyle;
    JMenuItem iFontArial, iFontCSMS, iFontTNR, iFont8, iFont12, iFont16, iFont20, iFont24, iFont28;
    JMenuItem iwhite, iblack, iblue;

    String fileName;
    String fileAddress;
    String selectedFont;
    Font arail, comicSansMS, timesNewRoman;

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();
    String lastText = "";
    boolean isUndoRedo = false;

    public static void main(String[] args) {
        new NotepadSwing();
    }

    public NotepadSwing() {
        createWindow();
        createTexArea();
        createMenu();
        createFileMenu();
        createEditMenu();
        createformatMenu();
        selectedFont = "Arial";
        createFont(16);
        wordWrap();
        window.setVisible(true);
    }

    public void createWindow() {
        window = new JFrame("Notepad");
        window.setSize(600, 500);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void createTexArea() {
        textArea = new JTextArea();
        textArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                recordHistory();
            }

            public void removeUpdate(DocumentEvent e) {
                recordHistory();
            }

            public void changedUpdate(DocumentEvent e) {
            }
        });
        scrollpane = new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        window.add(scrollpane);
    }

    public void createMenu() {
        menubar = new JMenuBar();
        window.setJMenuBar(menubar);

        filemenu = new JMenu("File");
        menubar.add(filemenu);

        editmenu = new JMenu("Edit");
        menubar.add(editmenu);

        formatmenu = new JMenu("Format");
        menubar.add(formatmenu);

        colormenu = new JMenu("Color");
        menubar.add(colormenu);
    }

    public void createFileMenu() {
        iNew = new JMenuItem("New");
        iNew.addActionListener(this);
        iNew.setActionCommand("New");
        filemenu.add(iNew);

        iOpen = new JMenuItem("Open");
        iOpen.addActionListener(this);
        iOpen.setActionCommand("Open");
        filemenu.add(iOpen);

        iSave = new JMenuItem("Save");
        iSave.addActionListener(this);
        iSave.setActionCommand("Save");
        filemenu.add(iSave);

        iSaveAs = new JMenuItem("Save As");
        iSaveAs.addActionListener(this);
        iSaveAs.setActionCommand("SaveAs");
        filemenu.add(iSaveAs);

        iExit = new JMenuItem("Exit");
        iExit.addActionListener(this);
        iExit.setActionCommand("Exit");
        filemenu.add(iExit);
    }

    public void createEditMenu() {
        iUndo = new JMenuItem("Undo");
        iUndo.addActionListener(this);
        iUndo.setActionCommand("Undo");
        editmenu.add(iUndo);

        iRedo = new JMenuItem("Redo");
        iRedo.addActionListener(this);
        iRedo.setActionCommand("Redo");
        editmenu.add(iRedo);
    }

    public void createformatMenu() {
        iWrap = new JMenuItem("Word Wrap: Off");
        iWrap.addActionListener(this);
        iWrap.setActionCommand("Word Wrap");
        formatmenu.add(iWrap);

        iFontStyle = new JMenu("Font Style");
        formatmenu.add(iFontStyle);

        iFontArial = new JMenuItem("Arial");
        iFontArial.addActionListener(this);
        iFontArial.setActionCommand("Arial");
        iFontStyle.add(iFontArial);

        iFontCSMS = new JMenuItem("Comic Sans MS");
        iFontCSMS.addActionListener(this);
        iFontCSMS.setActionCommand("Comic Sans MS");
        iFontStyle.add(iFontCSMS);

        iFontTNR = new JMenuItem("Times New Roman");
        iFontTNR.addActionListener(this);
        iFontTNR.setActionCommand("Times New Roman");
        iFontStyle.add(iFontTNR);

        iFontSize = new JMenu("Font");
        formatmenu.add(iFontSize);

        iFont8 = new JMenuItem("8");
        iFont8.addActionListener(this);
        iFont8.setActionCommand("size8");
        iFontSize.add(iFont8);

        iFont12 = new JMenuItem("12");
        iFont12.addActionListener(this);
        iFont12.setActionCommand("size12");
        iFontSize.add(iFont12);

        iFont16 = new JMenuItem("16");
        iFont16.addActionListener(this);
        iFont16.setActionCommand("size16");
        iFontSize.add(iFont16);

        iFont20 = new JMenuItem("20");
        iFont20.addActionListener(this);
        iFont20.setActionCommand("size20");
        iFontSize.add(iFont20);

        iFont24 = new JMenuItem("24");
        iFont24.addActionListener(this);
        iFont24.setActionCommand("size24");
        iFontSize.add(iFont24);

        iFont28 = new JMenuItem("28");
        iFont28.addActionListener(this);
        iFont28.setActionCommand("size28");
        iFontSize.add(iFont28);

        iwhite = new JMenuItem("White");
        iwhite.addActionListener(this);
        iwhite.setActionCommand("white");
        colormenu.add(iwhite);

        iblack = new JMenuItem("Black");
        iblack.addActionListener(this);
        iblack.setActionCommand("black");
        colormenu.add(iblack);

        iblue = new JMenuItem("Blue");
        iblue.addActionListener(this);
        iblue.setActionCommand("blue");
        colormenu.add(iblue);
    }

    public void newFile() {
        isUndoRedo = true;
        undoStack.clear();
        redoStack.clear();
        lastText = "";
        textArea.setText("");
        isUndoRedo = false;
        window.setTitle("New");
        fileName = null;
        fileAddress = null;
    }

    public void Open() {
        FileDialog fd = new FileDialog(window, "Open", FileDialog.LOAD);
        fd.setVisible(true);
        if (fd.getFile() != null) {
            fileName = fd.getFile();
            fileAddress = fd.getDirectory();
            window.setTitle(fileName);
            try {
                BufferedReader br = new BufferedReader(new FileReader(fileAddress + fileName));
                isUndoRedo = true;
                undoStack.clear();
                redoStack.clear();
                textArea.setText("");
                String line = null;
                while ((line = br.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                br.close();
                lastText = textArea.getText();
                isUndoRedo = false;
            } catch (Exception e) {
                isUndoRedo = false;
                System.out.println("File not found");
            }
        }
    }

    public void save() {
        if (fileName == null) {
            saveAs();
        } else {
            try {
                FileWriter fw = new FileWriter(fileAddress + fileName);
                fw.write(textArea.getText());
                fw.close();
            } catch (Exception e) {
                System.out.println("something went wrong");
            }
        }
    }

    public void saveAs() {
        FileDialog fd = new FileDialog(window, "Save", FileDialog.SAVE);
        fd.setVisible(true);
        if (fd.getFile() != null) {
            fileName = fd.getFile();
            fileAddress = fd.getDirectory();
            window.setTitle(fileName);
            try {
                FileWriter fw = new FileWriter(fileAddress + fileName);
                fw.write(textArea.getText());
                fw.close();
            } catch (Exception ex) {
                System.out.println("Something Wrong here!!");
            }
        }
    }

    public void exit() {
        System.exit(0);
    }

    public void recordHistory() {
        if (!isUndoRedo) {
            String current = textArea.getText();
            if (!current.equals(lastText)) {
                undoStack.push(lastText);
                redoStack.clear();
                lastText = current;
            }
        }
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            isUndoRedo = true;
            redoStack.push(textArea.getText());
            String prev = undoStack.pop();
            textArea.setText(prev);
            lastText = prev;
            isUndoRedo = false;
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            isUndoRedo = true;
            undoStack.push(textArea.getText());
            String next = redoStack.pop();
            textArea.setText(next);
            lastText = next;
            isUndoRedo = false;
        }
    }

    public void wordWrap() {
        if (wordWrapOn == false) {
            wordWrapOn = true;
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            iWrap.setText("Word Wrap: On");
        } else if (wordWrapOn == true) {
            wordWrapOn = false;
            textArea.setLineWrap(false);
            textArea.setWrapStyleWord(false);
            iWrap.setText("Word Wrap: Off");
        }
    }

    public void createFont(int fontSize) {
        arail = new Font("Arial", Font.PLAIN, fontSize);
        comicSansMS = new Font("Comic Sans MS", Font.PLAIN, fontSize);
        timesNewRoman = new Font("Times New Roman", Font.PLAIN, fontSize);
        setFont(selectedFont);
    }

    public void setFont(String font) {
        selectedFont = font;

        switch (selectedFont) {
            case "Arial":
                textArea.setFont(arail);
                break;
            case "Comic Sans MS":
                textArea.setFont(comicSansMS);
                break;
            case "Times New Roman":
                textArea.setFont(timesNewRoman);
                break;
            default:
                break;
        }
    }

    public void createColor(String color) {
        switch (color) {
            case "white":
                window.getContentPane().setBackground(Color.white);
                textArea.setBackground(Color.WHITE);
                textArea.setForeground(Color.BLACK);
                break;
            case "black":
                window.getContentPane().setBackground(Color.black);
                textArea.setBackground(Color.BLACK);
                textArea.setForeground(Color.WHITE);
                break;
            case "blue":
                window.getContentPane().setBackground(Color.BLUE);
                textArea.setBackground(Color.BLUE);
                textArea.setForeground(Color.WHITE);
                break;
        }
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        switch (command) {
            case "New":
                newFile();
                break;
            case "Open":
                Open();
                break;
            case "Save":
                save();
                break;
            case "SaveAs":
                saveAs();
                break;
            case "Exit":
                exit();
                break;
            case "Undo":
                undo();
                break;
            case "Redo":
                redo();
                break;
            case "Word Wrap":
                wordWrap();
                break;
            case "Arial":
                setFont(command);
                break;
            case "Comic Sans MS":
                setFont(command);
                break;
            case "Times New Roman":
                setFont(command);
                break;
            case "size8":
                createFont(8);
                break;
            case "size12":
                createFont(12);
                break;
            case "size16":
                createFont(16);
                break;
            case "size20":
                createFont(20);
                break;
            case "size24":
                createFont(24);
                break;
            case "size28":
                createFont(28);
                break;
            case "black":
                createColor(command);
                break;
            case "white":
                createColor(command);
                break;
            case "blue":
                createColor(command);
                break;
            default:
        }
    }
}