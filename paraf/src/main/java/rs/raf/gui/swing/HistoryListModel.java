package rs.raf.gui.swing;

import rs.raf.model.History;
import rs.raf.model.HistoryEntry;

import javax.swing.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.format.DateTimeFormatter;

public class HistoryListModel extends AbstractListModel<String> implements PropertyChangeListener {

    private final History history;

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public HistoryListModel(History history){
        this.history = history;
        history.addPropertyChangeListener(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if ("entryAdded".equals(event.getPropertyName())){
            int index = history.getEntries().size() - 1;
            fireIntervalAdded(this, index, index);
        }
    }

    @Override
    public int getSize() {
        return history.getEntries().size();
    }

    @Override
    public String getElementAt(int index) {
        HistoryEntry entry = history.getEntries().get(index);

        return "[" + entry.getTimestamp().format(TIME_FORMATTER) + "] " + entry.getText();
    }
}
