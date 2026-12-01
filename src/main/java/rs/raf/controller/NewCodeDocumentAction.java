package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.CodeDocument;
import rs.raf.model.Document;
import rs.raf.model.Folder;

import java.awt.event.ActionEvent;

public class NewCodeDocumentAction extends ParafAbstractAction {

    public NewCodeDocumentAction() {
        super("New Code Document", "Create a new code document");
    }

    @Override
    protected void perform(ActionEvent event) {
        Folder targetFolder = ActionUtils.getSelectedFolderOrRoot();
        Document document = new CodeDocument(CodeDocument.nextDefaultName());

        targetFolder.addChild(document);

        MainFrame.getInstance().getEditorPanel().openDocument(document);
        ApplicationFramework.getInstance().getHistory().addEntry("Created \"" + document.getName() + "\"");
    }
}
