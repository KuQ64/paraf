package rs.raf.gui.swing;

import rs.raf.model.Folder;
import rs.raf.model.MapNode;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.IdentityHashMap;
import java.util.Map;

public class ProjectTreeModel extends DefaultTreeModel implements PropertyChangeListener {

    private final Map<MapNode, DefaultMutableTreeNode> treeNodes = new IdentityHashMap<>();

    public ProjectTreeModel(Folder rootFolder){
        super(new DefaultMutableTreeNode(rootFolder, !rootFolder.isLeaf()), true);

        buildTree(rootFolder, (DefaultMutableTreeNode) getRoot());
    }

    private void buildTree(MapNode modelNode, DefaultMutableTreeNode treeNode){
        treeNodes.put(modelNode, treeNode);

        modelNode.addPropertyChangeListener(this);

        for (MapNode child : modelNode.getChildren()){
            DefaultMutableTreeNode childTreeNode = new DefaultMutableTreeNode(child, !child.isLeaf());
            treeNode.add(childTreeNode);

            buildTree(child, childTreeNode);
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        MapNode changedNode = (MapNode) evt.getSource();

        if ("name".equals(evt.getPropertyName())){
            DefaultMutableTreeNode treeNode = treeNodes.get(changedNode);

            if (treeNode != null){
                nodeChanged(treeNode);
            }

            return;
        }

        if ("children".equals(evt.getPropertyName())){
            DefaultMutableTreeNode parentTreeNode = treeNodes.get(changedNode);

            if (parentTreeNode == null)
                return;

            if (evt.getNewValue() instanceof MapNode){
                MapNode child = (MapNode) evt.getNewValue();

                DefaultMutableTreeNode childTreeNode = new DefaultMutableTreeNode(child, !child.isLeaf());

                buildTree(child, childTreeNode);

                insertNodeInto(childTreeNode, parentTreeNode, parentTreeNode.getChildCount());
            }
            else if (evt.getOldValue() instanceof MapNode) {
                MapNode child = (MapNode) evt.getOldValue();

                DefaultMutableTreeNode childTreeNode = treeNodes.get(child);

                if (childTreeNode != null) {
                    removeTreeListeners(child);
                    removeNodeFromParent(childTreeNode);
                }
            }
        }
    }

    private void removeTreeListeners(MapNode node){
        node.removePropertyChangeListener(this);

        for (MapNode child : node.getChildren()){
            removeTreeListeners(child);
        }

        treeNodes.remove(node);
    }
}
