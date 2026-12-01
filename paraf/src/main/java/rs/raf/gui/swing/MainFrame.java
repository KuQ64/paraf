package rs.raf.gui.swing;

import rs.raf.controller.ActionManager;
import rs.raf.controller.OpenDocumentMouseListener;
import rs.raf.core.ApplicationFramework;
import rs.raf.model.MapNode;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

public class MainFrame extends JFrame {

    private static MainFrame instance;

    public static final String TITLE = "Paraf";

    private static final String FILE_MENU_TITLE = "File";

    private final EditorPanel editorPanel;
    private final JTree documentTree;
    private final JList<String> historyList;

    private MainFrame() {
        setTitle(TITLE);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width * 3 / 4, screenSize.height * 3 / 4);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        setJMenuBar(createMenuBar());

        add(createToolBar(), BorderLayout.NORTH);

        documentTree = new JTree(new ProjectTreeModel(ApplicationFramework.getInstance().getRootFolder()));
        documentTree.setRootVisible(true);
        documentTree.setShowsRootHandles(true);

        documentTree.addMouseListener(new OpenDocumentMouseListener(documentTree));
        documentTree.getModel().addTreeModelListener(new AutoExpandTreeListener(documentTree));

        historyList = new JList<>(new HistoryListModel(ApplicationFramework.getInstance().getHistory()));

        editorPanel = new EditorPanel();

        add(createProjectPanel(), BorderLayout.WEST);
        add(editorPanel, BorderLayout.CENTER);
        add(createHistoryPanel(), BorderLayout.EAST);
    }

    public static MainFrame getInstance(){
        if (instance == null){
            instance = new MainFrame();
        }

        return instance;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu(FILE_MENU_TITLE);

        ActionManager actionManager = ActionManager.getInstance();

        fileMenu.add(actionManager.getNewDocumentAction());
        fileMenu.add(actionManager.getNewCodeDocumentAction());
        fileMenu.add(actionManager.getNewFolderAction());

        fileMenu.addSeparator();

        fileMenu.add(actionManager.getExitAction());

        menuBar.add(fileMenu);

        return menuBar;
    }

    private JToolBar createToolBar(){
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        ActionManager actionManager = ActionManager.getInstance();

        toolBar.add(actionManager.getNewDocumentAction());
        toolBar.add(actionManager.getNewCodeDocumentAction());
        toolBar.add(actionManager.getNewFolderAction());
        toolBar.add(actionManager.getExitAction());

        return toolBar;
    }

    private JPanel createProjectPanel(){
        JPanel projectPanel = new JPanel(new BorderLayout());

        projectPanel.setBorder(BorderFactory.createTitledBorder("Project"));
        projectPanel.setPreferredSize(new Dimension(230, 0));
        projectPanel.add(new JScrollPane(documentTree), BorderLayout.CENTER);

        return projectPanel;
    }

    private JPanel createHistoryPanel(){
        JPanel historyPanel = new JPanel(new BorderLayout());

        historyPanel.setBorder(BorderFactory.createTitledBorder("History"));
        historyPanel.setPreferredSize(new Dimension(230, 0));
        historyPanel.add(new JScrollPane(historyList), BorderLayout.CENTER);

        return historyPanel;
    }

    public MapNode getSelectedNode(){
        TreePath selectedPath = documentTree.getSelectionPath();

        if (selectedPath == null){
            return null;
        }

        DefaultMutableTreeNode selectedTreeNode = (DefaultMutableTreeNode) selectedPath.getLastPathComponent();

        return (MapNode) selectedTreeNode.getUserObject();
    }

    public EditorPanel getEditorPanel(){
        return editorPanel;
    }
}