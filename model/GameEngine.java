package model;

import controller.KeyHandler;

public class GameEngine {

    private GameState gameState;
    private KeyHandler keyHandler;

    public GameEngine(GameState gameState) {
        this.gameState = gameState;
    }
    
    public void update() {

        if (keyHandler.isUpPressed()) {
            gameState.getPlayer().move(0, -5);
        }
        if (keyHandler.isDownPressed()) {
            gameState.getPlayer().move(0, 5);
        }
        if (keyHandler.isLeftPressed()) {
            gameState.getPlayer().move(-5, 0);
        }
        if (keyHandler.isRightPressed()) {
            gameState.getPlayer().move(5, 0);
        }
    }

    public void setKeyHandler(KeyHandler keyHandler) { this.keyHandler = keyHandler; }

}
