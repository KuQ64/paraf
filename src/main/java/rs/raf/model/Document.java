package rs.raf.model;

import java.util.Collections;
import java.util.List;

public abstract class Document extends MapNode {

    private String content = "";

    public Document(String name) {
        super(name);
    }

    public abstract boolean isMonospaced();

    public abstract boolean isLineWrapEnabled();

    @Override
    public List<MapNode> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public boolean isLeaf() {
        return true;
    }

    public String getContent(){
        return content;
    }

    public void setContent(String content){
        this.content = content;
    }
}
