import javax.swing.event.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class NotesApplication extends JFrame implements ActionListener {

    // Declare components
    JMenuBar menuBar;
    JMenu fileMenu;
    JMenuItem openItem, saveItem, clearItem, exitItem;
    JMenu fontMenu, styleMenu, sizeMenu;
    JMenuItem boldItem, italicItem, plainItem, boldItalicItem;
    JMenuItem smallItem, mediumItem, largeItem;
    JToolBar toolBar;
    JButton boldButton, italicButton, clearButton, saveButton;
    JLabel statusLabel;
    JTextArea textArea;


    // Constructor
    public NotesApplication() {

        // JFrame properties
        setTitle("Notes Application");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create menu bar
        menuBar = new JMenuBar();
        // Create toolbar
        toolBar = new JToolBar();
        // Create status bar
        statusLabel = new JLabel("Words: 0 | Characters: 0");


        // Create menu
        fileMenu = new JMenu("File");
        fontMenu = new JMenu("Font");
        styleMenu = new JMenu("Style");
        sizeMenu = new JMenu ("Size");

        // Create menu items
        clearItem = new JMenuItem("Clear");
        exitItem = new JMenuItem("Exit");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        boldItem = new JMenuItem("Bold");
        italicItem = new JMenuItem("Italic");
        plainItem = new JMenuItem("Plain Text");
        boldItalicItem = new JMenuItem("Bold Italic");
        smallItem = new JMenuItem("Small");
        mediumItem = new JMenuItem("Medium");
        largeItem = new JMenuItem("Large");

        // Create toolbar buttons
        boldButton = new JButton("Bold");
        italicButton = new JButton("Italic");
        clearButton = new JButton("Clear");
        saveButton = new JButton("Save");

        // Add buttons to toolbar
        toolBar.add(boldButton);
        toolBar.add(italicButton);
        toolBar.add(clearButton);
        toolBar.add(saveButton);



        // Add menu items to menu
        fileMenu.add(clearItem);
        fileMenu.add(exitItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        styleMenu.add(boldItem);
        styleMenu.add(italicItem);
        styleMenu.add(plainItem);
        styleMenu.add(boldItalicItem);
        sizeMenu.add(smallItem);
        sizeMenu.add(mediumItem);
        sizeMenu.add(largeItem);



        // Add menu to menu bar
        menuBar.add(fileMenu);
        fontMenu.add(styleMenu);
        fontMenu.add(sizeMenu);



        // Attach menu bar to JFrame
        setJMenuBar(menuBar);
        menuBar.add(fontMenu);

        // Create text area
        textArea = new JTextArea();
        // Add text area with scrolling

        add(new JScrollPane(textArea), BorderLayout.CENTER);


        // Add toolbar to JFrame
        add(toolBar, BorderLayout.NORTH);

        add(statusLabel, BorderLayout.SOUTH);

        textArea.getDocument().addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateStatus();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateStatus();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateStatus();
            }
        });




        // Register event listeners
        clearItem.addActionListener(this);
        exitItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        boldItem.addActionListener(this);
        italicItem.addActionListener(this);
        plainItem.addActionListener(this);
        boldItalicItem.addActionListener(this);
        smallItem.addActionListener(this);
        mediumItem.addActionListener(this);
        largeItem.addActionListener(this);
        boldButton.addActionListener(this);
        italicButton.addActionListener(this);
        clearButton.addActionListener(this);
        saveButton.addActionListener(this);

        setupKeyboardShortcuts();
        // Display window
        setVisible(true);
    }
    public void updateStatus() {

        String text = textArea.getText().trim();

        int words;

        if (text.isEmpty()) {
            words = 0;
        } else {
            words = text.split("\\s+").length;
        }

        int characters = textArea.getText().length();

        statusLabel.setText(
                "Words: " + words +
                        " | Characters: " + characters
        );
    }
    public void setupKeyboardShortcuts() {

        InputMap inputMap = getRootPane().getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        ActionMap actionMap = getRootPane().getActionMap();

        // CTRL + S = SAVE
        inputMap.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK), "save");

        actionMap.put("save", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveItem.doClick();
            }
        });

        // CTRL + O = OPEN
        inputMap.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK), "open");

        actionMap.put("open", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openItem.doClick();
            }
        });

        // CTRL + B = BOLD
        inputMap.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_B, InputEvent.CTRL_DOWN_MASK), "bold");

        actionMap.put("bold", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boldItem.doClick();
            }
        });

        // CTRL + I = ITALIC
        inputMap.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_I, InputEvent.CTRL_DOWN_MASK), "italic");

        actionMap.put("italic", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                italicItem.doClick();
            }
        });

        // CTRL + N = NEW DOCUMENT
        inputMap.put(KeyStroke.getKeyStroke(
                KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK), "new");

        actionMap.put("new", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearItem.doClick();
            }
        });
    }



    // Handle menu item selections
    @Override
    public void actionPerformed(ActionEvent e) {

        // OPEN FILE
        if (e.getSource() == openItem) {

            JFileChooser openChooser = new JFileChooser();

            int openResult = openChooser.showOpenDialog(this);

            if (openResult == JFileChooser.APPROVE_OPTION) {

                try {

                    Path path = openChooser.getSelectedFile().toPath();

                    String content = Files.readString(path);

                    textArea.setText(content);

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(this,
                            "Error opening file!");
                }
            }

        }

        // SAVE FILE
        else if (e.getSource() == saveItem || e.getSource() == saveButton) {

            JFileChooser saveChooser = new JFileChooser();

            int saveResult = saveChooser.showSaveDialog(this);

            if (saveResult == JFileChooser.APPROVE_OPTION) {

                try {

                    Path path = saveChooser.getSelectedFile().toPath();

                    Files.writeString(path, textArea.getText());

                    JOptionPane.showMessageDialog(this,
                            "File saved successfully!");

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(this,
                            "Error saving file!");
                }
            }

        }
        // BOLD
        else if (e.getSource() == boldItem || e.getSource() == boldButton) {

            textArea.setFont(
                    textArea.getFont().deriveFont(Font.BOLD)
            );

        }

// ITALIC
        else if (e.getSource() == italicItem || e.getSource() == italicButton) {

            textArea.setFont(
                    textArea.getFont().deriveFont(Font.ITALIC)
            );

        }

// PLAIN TEXT
        else if (e.getSource() == plainItem) {

            textArea.setFont(
                    textArea.getFont().deriveFont(Font.PLAIN)
            );

        }

// BOLD ITALIC
        else if (e.getSource() == boldItalicItem) {

            textArea.setFont(
                    textArea.getFont().deriveFont(Font.BOLD | Font.ITALIC)
            );

        }

// SMALL SIZE
        else if (e.getSource() == smallItem) {

            textArea.setFont(
                    textArea.getFont().deriveFont(12f)
            );

        }

// MEDIUM SIZE
        else if (e.getSource() == mediumItem) {

            textArea.setFont(
                    textArea.getFont().deriveFont(16f)
            );

        }

// LARGE SIZE
        else if (e.getSource() == largeItem) {

            textArea.setFont(
                    textArea.getFont().deriveFont(22f)
            );

        }

        // CLEAR TEXT
        else if (e.getSource() == clearItem || e.getSource() == clearButton) {

            textArea.setText("");

        }

        // EXIT APPLICATION
        else if (e.getSource() == exitItem) {

            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?"
            );

            if (answer == JOptionPane.YES_OPTION) {

                System.exit(0);
            }
        }
    }

            // Main method
            public static void main (String[]args){
                new NotesApplication();
            }
        }



