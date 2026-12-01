package rs.raf.controller;

import rs.raf.model.Document;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class DocumentTextListener implements DocumentListener {

    private final JTextArea textArea;
    private final Document document;

    public DocumentTextListener(JTextArea textArea, Document document){
        this.textArea = textArea;
        this.document = document;
    }

    private void updateContent(){
        document.setContent(textArea.getText());
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        updateContent();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        updateContent();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        updateContent();
    }
}
