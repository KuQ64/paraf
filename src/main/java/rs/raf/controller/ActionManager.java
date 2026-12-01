package rs.raf.controller;

public class ActionManager {

    private static ActionManager instance;

    private final NewDocumentAction newDocumentAction;
    private final NewCodeDocumentAction newCodeDocumentAction;
    private final NewFolderAction newFolderAction;
    private final OpenDocumentAction openDocumentAction;
    private final ExitAction exitAction;

    private ActionManager(){
        newDocumentAction = new NewDocumentAction();
        newCodeDocumentAction = new NewCodeDocumentAction();
        newFolderAction = new NewFolderAction();
        openDocumentAction = new OpenDocumentAction();
        exitAction = new ExitAction();
    }

    public static ActionManager getInstance(){
        if (instance == null)
            instance = new ActionManager();

        return instance;
    }

    public NewDocumentAction getNewDocumentAction() {
        return newDocumentAction;
    }

    public NewCodeDocumentAction getNewCodeDocumentAction() {
        return newCodeDocumentAction;
    }

    public NewFolderAction getNewFolderAction() {
        return newFolderAction;
    }

    public OpenDocumentAction getOpenDocumentAction() {
        return openDocumentAction;
    }

    public ExitAction getExitAction() {
        return exitAction;
    }
}
