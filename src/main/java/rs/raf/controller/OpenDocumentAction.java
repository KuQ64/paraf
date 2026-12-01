package rs.raf.controller;

import rs.raf.gui.swing.MainFrame;
import rs.raf.model.Document;
import rs.raf.model.MapNode;

import java.awt.event.ActionEvent;

public class OpenDocumentAction extends ParafAbstractAction{

    public OpenDocumentAction(){
        super("Open Document", "Open selected document");
    }

    @Override
    protected void perform(ActionEvent event) {
        MapNode selectedNode = MainFrame.getInstance().getSelectedNode();

        if (selectedNode instanceof Document document)
            MainFrame.getInstance().getEditorPanel().openDocument(document);
    }
}
