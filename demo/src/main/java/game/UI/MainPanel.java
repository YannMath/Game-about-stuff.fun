package game.UI;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel {
    private GamePanel gamePanel = new GamePanel();
    private MenuPanel menuPanel = new MenuPanel();
    private CardLayout cards = new CardLayout();

    private boolean menuOpen = false;

    public MainPanel() {
        setLayout(cards);

        add(gamePanel, "game");
        add(menuPanel, "menu");
        cards.show(this, "game");
    }

    public void toggleMenu() {
        System.out.println("[LOG] Toggled menu");
        if (!menuOpen) {
            cards.show(this, "menu");
            menuOpen = true;
        }
        else {
            cards.show(this, "game");
            menuOpen = false;
        }
    }

    public GamePanel getGamePanel() {
        return gamePanel;
    }
}