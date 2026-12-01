package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.Document;
import rs.raf.model.Folder;
import rs.raf.model.PlainDocument;

import java.awt.event.ActionEvent;

public class NewDocumentAction extends ParafAbstractAction {

    public NewDocumentAction() {
        super("New Document", "Create a new plain text document");
    }

    @Override
    protected void perform(ActionEvent event) {
        Folder targetFolder = ActionUtils.getSelectedFolderOrRoot();
        Document document = new PlainDocument(PlainDocument.nextDefaultName());

        targetFolder.addChild(document);

        MainFrame.getInstance().getEditorPanel().openDocument(document);
        ApplicationFramework.getInstance().getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}


