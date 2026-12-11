import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Stack;


import javax.swing.*;
import javax.swing.event.*;

public class NotepadSwing extends JFrame {
    JTextArea textArea;
    
    JMenuBar menuBar;
    JMenu fileMenu, editMenu, formatMenu, helpMenu;
    JMenuItem newItem, openItem, saveItem, exitItem;
    JMenuItem undoItem, redoItem, cutItem, copyItem, pasteItem, selectAllItem;
    JMenuItem fg, bg, aboutItem;

    Stack<String> undoStack = new Stack<>();
    Stack<String> redoStack = new Stack<>();
    String lastText = "";
    boolean isUndoRedo = false;

    public NotepadSwing() {
        setTitle("Swing Notepad");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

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

        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        exitItem = new JMenuItem("Exit");

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        editMenu = new JMenu("Edit");
        undoItem = new JMenuItem("Undo");
        redoItem = new JMenuItem("Redo");
        cutItem = new JMenuItem("Cut");
        copyItem = new JMenuItem("Copy");
        pasteItem = new JMenuItem("Paste");
        selectAllItem = new JMenuItem("Select All");

        editMenu.add(undoItem);
        editMenu.add(redoItem);
        editMenu.addSeparator();
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(selectAllItem);

        formatMenu = new JMenu("Format");
        fg = new JMenuItem("Foreground");
        bg = new JMenuItem("Background");

        formatMenu.add(fg);
        formatMenu.add(bg);

        helpMenu = new JMenu("Help");
        aboutItem = new JMenuItem("About");
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        newItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                isUndoRedo = true;
                undoStack.clear();
                redoStack.clear();
                lastText = "";
                textArea.setText("");
                isUndoRedo = false;
                setTitle("Untitled - Swing Notepad");
            }
        });

        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                int option = chooser.showOpenDialog(NotepadSwing.this);

                if (option == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try {
                        BufferedReader reader = new BufferedReader(new FileReader(file));
                        isUndoRedo = true;
                        undoStack.clear();
                        redoStack.clear();
                        textArea.setText("");
                        String line;
                        while ((line = reader.readLine()) != null) {
                            textArea.append(line + "\n");
                        }
                        reader.close();
                        lastText = textArea.getText();
                        isUndoRedo = false;
                        setTitle(file.getName() + " - Swing Notepad");
                    } catch (Exception ex) {
                        isUndoRedo = false;
                        JOptionPane.showMessageDialog(NotepadSwing.this, "Cannot open file");
                    }
                }
            }
        });

        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser chooser = new JFileChooser();
                int option = chooser.showSaveDialog(NotepadSwing.this);

                if (option == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try {
                        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                        writer.write(textArea.getText());
                        writer.close();
                        setTitle(file.getName() + " - Swing Notepad");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(NotepadSwing.this, "Cannot save file");
                    }
                }
            }
        });

        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        undoItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!undoStack.isEmpty()) {
                    isUndoRedo = true;
                    redoStack.push(textArea.getText());
                    String prev = undoStack.pop();
                    textArea.setText(prev);
                    lastText = prev;
                    isUndoRedo = false;
                }
            }
        });

        redoItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!redoStack.isEmpty()) {
                    isUndoRedo = true;
                    undoStack.push(textArea.getText());
                    String next = redoStack.pop();
                    textArea.setText(next);
                    lastText = next;
                    isUndoRedo = false;
                }
            }
        });

        cutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.cut();
            }
        });

        copyItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.copy();
            }
        });

        pasteItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.paste();
            }
        });

        selectAllItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.selectAll();
            }
        });

        fg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Color color = JColorChooser.showDialog(NotepadSwing.this, "Select Text Color", textArea.getForeground());
                if (color != null) {
                    textArea.setForeground(color);
                }
            }
        });

        bg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Color color = JColorChooser.showDialog(NotepadSwing.this, "Select Background Color", textArea.getBackground());
                if (color != null) {
                    textArea.setBackground(color);
                }
            }
        });

        aboutItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(NotepadSwing.this, "Simple Swing Notepad");
            }
        });

        setVisible(true);
    }

    private void recordHistory() {
        if (!isUndoRedo) {
            String current = textArea.getText();
            if (!current.equals(lastText)) {
                undoStack.push(lastText);
                redoStack.clear();
                lastText = current;
            }
        }
    }

    public static void main(String[] args) {
        new NotepadSwing();
    }
}