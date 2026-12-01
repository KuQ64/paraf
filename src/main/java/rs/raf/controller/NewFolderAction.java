package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.model.Folder;

import java.awt.event.ActionEvent;

public class NewFolderAction extends ParafAbstractAction {

    public NewFolderAction() {
        super("New Folder", "Create a new folder");
    }

    @Override
    protected void perform(ActionEvent event) {
        Folder targetFolder = ActionUtils.getSelectedFolderOrRoot();
        Folder newFolder = new Folder(Folder.nextDefaultName());

        targetFolder.addChild(newFolder);

        ApplicationFramework.getInstance().getHistory().addEntry("Created folder \"" + newFolder.getName() + "\"");
    }
}