package rs.raf.controller;

import javax.swing.*;
import javax.swing.tree.TreePath;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class OpenDocumentMouseListener extends MouseAdapter {

    private final JTree documentTree;

    public OpenDocumentMouseListener(JTree documentTree){
        this.documentTree = documentTree;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() != 2)
            return;

        TreePath path = documentTree.getPathForLocation(e.getX(), e.getY());

        if (path == null)
            return;

        documentTree.setSelectionPath(path);

        ActionManager.getInstance().getOpenDocumentAction().actionPerformed(new ActionEvent(documentTree, ActionEvent.ACTION_PERFORMED, null));
    }
}
