package main;

import controller.GameController;
import model.GameEngine;
import model.GameState;
import view.*;


public class Main {

    public static void main(String[] args) {

        GameState gameState = new GameState(); // model stockant l'état du jeu
        GameEngine gameEngine = new GameEngine(gameState);
    
        GameView gameView = new GameView(gameState); // GameView est la JFrame, elle contient le GamePanel
        GamePanel gamePanel = gameView.getGamePanel(); // JPanel principal

        new GameController(gameState, gameEngine, gameView, gamePanel);

    }

}
