package rs.raf.controller;

import rs.raf.core.ApplicationFramework;
import rs.raf.gui.swing.MainFrame;
import rs.raf.model.Folder;
import rs.raf.model.MapNode;

public class ActionUtils {

    public static Folder getSelectedFolderOrRoot(){
        MapNode selectedNode = MainFrame.getInstance().getSelectedNode();

        for (MapNode node = selectedNode; node != null; node = node.getParent()){
            if (node instanceof Folder folder)
                return folder;
        }

        return ApplicationFramework.getInstance().getRootFolder();
    }
}
