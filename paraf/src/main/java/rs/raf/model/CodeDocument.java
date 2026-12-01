package rs.raf.model;

public class CodeDocument extends Document{
    private static int counter = 1;

    public static synchronized String nextDefaultName() {
        return "Code" + counter++;
    }

    public CodeDocument(String name){
        super(name);
    }

    @Override
    public boolean isMonospaced() {
        return true;
    }

    @Override
    public boolean isLineWrapEnabled() {
        return false;
    }
}
