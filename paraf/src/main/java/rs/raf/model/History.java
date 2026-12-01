package rs.raf.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class History {

    private final List<HistoryEntry> entries;
    private final PropertyChangeSupport changeSupport;

    public History(){
        entries = new ArrayList<>();
        changeSupport = new PropertyChangeSupport(this);
    }

    public void addEntry(String text){
        HistoryEntry entry = new HistoryEntry(text);
        entries.add(entry);

        changeSupport.firePropertyChange("entryAdded", null, entry);
    }

    public List<HistoryEntry> getEntries(){
        return Collections.unmodifiableList(entries);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener){
        changeSupport.addPropertyChangeListener(listener);
    }
}
