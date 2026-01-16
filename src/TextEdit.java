import javax.swing.*;
import java.awt.*;
import java.io.*;

public class TextEdit {

    private static File currentFile = null;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sunisa Khochuamklang 68160047 เลขที่ n76");
        frame.setSize(700, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Tahoma", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(textArea);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSaveAs = new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Exit");

        menuFile.add(itemNew);
        menuFile.add(itemOpen);
        menuFile.add(itemSave);
        menuFile.add(itemSaveAs);
        menuFile.addSeparator();
        menuFile.add(itemExit);
        menuBar.add(menuFile);

        frame.setJMenuBar(menuBar);


        itemNew.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
            frame.setTitle("Untitled - Simple Text Editor");
        });

        itemOpen.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                currentFile = fileChooser.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
                    textArea.setText("");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        textArea.append(line + "\n");
                    }
                    frame.setTitle(currentFile.getName() + " - Text Editor");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error reading file: " + ex.getMessage());
                }
            }
        });

        itemSaveAs.addActionListener(e -> {
            saveAs(frame, textArea);
        });

        itemSave.addActionListener(e -> {
            if (currentFile == null) {
                saveAs(frame, textArea);
            } else {
                saveToFile(currentFile, textArea.getText(), frame);
            }
        });

        itemExit.addActionListener(e -> System.exit(0));

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private static void saveAs(JFrame frame, JTextArea textArea) {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            saveToFile(currentFile, textArea.getText(), frame);
            frame.setTitle(currentFile.getName() + " - Text Editor");
        }
    }

    private static void saveToFile(File file, String content, JFrame frame) {
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.write(content);
            JOptionPane.showMessageDialog(frame, "Saved successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving file: " + ex.getMessage());
        }
    }
}