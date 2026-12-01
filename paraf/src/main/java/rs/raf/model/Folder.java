package rs.raf.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Folder extends MapNode {

    private static int counter = 1;

    public static synchronized String nextDefaultName() {
        return "Folder" + counter++;
    }

    private final List<MapNode> children;

    public Folder(String name) {
        super(name);
        this.children = new ArrayList<>();
    }

    public void addChild(MapNode child) {
        if (!children.contains(child) && child != null && child.getParent() == null) {
            children.add(child);
            child.setParent(this);

            fireChange("children", null, child);
        }
    }

    public void removeChild(MapNode child) {
        if (children.remove(child)){
            child.setParent(null);

            fireChange("children", child, null);
        }

    }

    @Override
    public boolean isLeaf() {
        return false;
    }

    @Override
    public List<MapNode> getChildren() {
            return Collections.unmodifiableList(children);
        }
}

