package rs.raf.core;


import rs.raf.gui.swing.MainFrame;
import rs.raf.model.Folder;
import rs.raf.model.History;

public class ApplicationFramework {

    private static ApplicationFramework instance;

    private final Folder rootFolder;

    private final History history;

    private ApplicationFramework(){
        rootFolder = new Folder("Project");
        history = new History();
    }

    public static ApplicationFramework getInstance(){
        if (instance == null){
            instance = new ApplicationFramework();
        }

        return instance;
    }

    public void initialize() {
        MainFrame.getInstance().setVisible(true);
    }

    public Folder getRootFolder() {
        return rootFolder;
    }

    public History getHistory(){
        return history;
    }
}
