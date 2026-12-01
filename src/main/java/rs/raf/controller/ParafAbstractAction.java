package rs.raf.controller;

import rs.raf.gui.swing.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;

public abstract class ParafAbstractAction extends AbstractAction {

    public ParafAbstractAction(String name, String description){
        putValue(Action.NAME, name);
        putValue(Action.SHORT_DESCRIPTION, description);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        try{
            perform(event);
        }
        catch (Exception e){
            String message = e.getMessage();

            if (message == null || message.isEmpty()){
                message = "An error occurred while executing the action.";
            }

            JOptionPane.showMessageDialog(MainFrame.getInstance(), message, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    protected abstract void perform(ActionEvent event) throws Exception;
}
