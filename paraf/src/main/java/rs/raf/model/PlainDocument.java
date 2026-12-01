package rs.raf.model;

public class PlainDocument extends Document{

    private static int counter = 1;

    public static synchronized String nextDefaultName() {
        return "Document" + counter++;
    }

    public PlainDocument(String name){
        super(name);
    }

    @Override
    public boolean isMonospaced() {
        return false;
    }

    @Override
    public boolean isLineWrapEnabled() {
        return true;
    }
}
