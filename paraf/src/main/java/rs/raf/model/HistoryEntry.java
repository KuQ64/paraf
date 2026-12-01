package rs.raf.model;

import java.time.LocalDateTime;

public class HistoryEntry {

    private final LocalDateTime timestamp;
    private final String text;

    public HistoryEntry(String text){
        this.timestamp = LocalDateTime.now();
        this.text = text;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }

    public String getText(){
        return text;
    }

}
