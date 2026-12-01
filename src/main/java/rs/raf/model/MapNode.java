package rs.raf.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.List;

public abstract class MapNode{

    private String name;
    private MapNode parent;

    private final PropertyChangeSupport changeSupport = new PropertyChangeSupport(this);


    public MapNode(String name) {
            this.name = name;
        }


    protected void fireChange(String property, Object oldValue, Object newValue){
        changeSupport.firePropertyChange(property, oldValue, newValue);
    }

    public abstract List<MapNode> getChildren();

    public abstract boolean isLeaf();

    public void addPropertyChangeListener(PropertyChangeListener listener){
        changeSupport.addPropertyChangeListener(listener);
    }

    @Override
    public String toString() {
        return name;
    }

    public MapNode getParent() {
        return parent;
    }

    void setParent(MapNode parent) {
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        String oldName = this.name;
        this.name = name;

        fireChange("name", oldName, name);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener){
        changeSupport.removePropertyChangeListener(listener);
    }
}
