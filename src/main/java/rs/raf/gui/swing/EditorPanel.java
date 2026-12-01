package rs.raf.gui.swing;

import rs.raf.controller.DocumentTextListener;
import rs.raf.model.Document;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class EditorPanel extends JPanel {

    private static final int TEXT_MARGIN = 8;
    private static final int FONT_SIZE = 14;

    private final JTabbedPane tabbedPane;
    private final Map<Document, JScrollPane> openTabs;

    public EditorPanel(){
        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();
        openTabs = new HashMap<>();

        add(tabbedPane, BorderLayout.CENTER);
    }

    public void openDocument(Document document){
        if (openTabs.containsKey(document)){
            tabbedPane.setSelectedComponent(openTabs.get(document));
            return;
        }

        JTextArea textArea = new JTextArea();
        textArea.setText(document.getContent());
        textArea.setLineWrap(document.isLineWrapEnabled());
        textArea.setWrapStyleWord(document.isLineWrapEnabled());

        String fontFamily;

        if (document.isMonospaced())
            fontFamily = Font.MONOSPACED;
        else
            fontFamily = Font.SANS_SERIF;

        textArea.setFont(new Font(fontFamily, Font.PLAIN, FONT_SIZE));
        textArea.setBorder(BorderFactory.createEmptyBorder(TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN, TEXT_MARGIN));

        textArea.getDocument().addDocumentListener(new DocumentTextListener(textArea, document));

        JScrollPane scrollPane = new JScrollPane(textArea);

        openTabs.put(document, scrollPane);

        tabbedPane.addTab(document.getName(), scrollPane);
        tabbedPane.setSelectedComponent(scrollPane);
    }
}
