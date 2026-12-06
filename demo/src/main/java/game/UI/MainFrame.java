package game.UI;

import java.awt.event.ActionEvent;
import javax.swing.*;

public class MainFrame extends JFrame {
    private final MainPanel mainPanel = new MainPanel();
    private boolean isFullscreen = false;

    public MainFrame() {
        add(mainPanel);
    }

    public void toggleMenu() {
        mainPanel.toggleMenu();
    }

    public void toggleFullscreen() {
        toggleFullscreen(!isFullscreen);
    }

    public void toggleFullscreen(boolean setFullscreen) {
        if (setFullscreen) {
            dispose();
            setUndecorated(true);
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setVisible(true);
            isFullscreen = true;
        } else {
            dispose();
            setUndecorated(false);
            setExtendedState(JFrame.NORMAL);
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
            isFullscreen = false;
        }
    }

    public void inputSetup() {
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("F11"), "fullscreen");
        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "toggleMenu");
        
        actionMap.put("fullscreen", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleFullscreen();
            }
        });
        actionMap.put("toggleMenu", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleMenu();
            }
        });
    }

    public GamePanel getGamePanel() {
        return mainPanel.getGamePanel();
    }
}
