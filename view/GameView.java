package view;

import javax.swing.*;

import model.GameState;

public class GameView extends JFrame {
    private GamePanel gamePanel;

    public GameView(GameState gameState) {
        gamePanel = new GamePanel(gameState);
        setTitle("Factory Game");
        setResizable(false); // ne peut pas être redimensionné
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(gamePanel);
        pack(); // obligatoire pour que ca marche avec le preffered size de GamePanel
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public GamePanel getGamePanel() { return gamePanel; }
}
