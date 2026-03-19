package controller;

import java.awt.event.ActionEvent;

import enums.MachineType;
import model.GameEngine;
import model.GameState;
import model.Item;
import view.GamePanel;
import view.GameView;
import view.StartMenuPanel;

public class GameController {

    // Models
    private GameState gameState;
    private GameEngine gameEngine;

    // Views
    private GameView gameView;
    private GamePanel gamePanel;

    // Controllers
    private GameLoop gameLoop;
    private InputController inputController;
    
    public GameController(GameState gameState, GameEngine gameEngine, GameView gameView, GamePanel gamePanel) {
        this.gameState = gameState;
        this.gameEngine = gameEngine;
        this.gameView = gameView;
        this.gamePanel = gamePanel;

        // Controller auquel on délègue la gestion des évènements claviers/souris
        inputController = new InputController(gameState, gameEngine, gameView, gamePanel);

        // Définition de l'attribut gameController des vues afin que leurs boutons puissent déléguer la gestion de leur click au gameController
        gamePanel.setGameController(this);
        gamePanel.getInventoryPanel().setGameController(this);
        gamePanel.getShopPanel().setGameController(this);
        gamePanel.getStartMenuPanel().setGameController(this);
        
        // Menu de démarrage
        StartMenuPanel startMenuPanel = gamePanel.getStartMenuPanel();
        startMenuPanel.getNewgameButton().addActionListener(e -> {
            startGame();
        });

        // SHAME
        MachineType.initializeTileTypes();
        
    }

    public void handleInventorySellButton(ActionEvent e, Item r) {
        gameState.getInventory().removeResource(r, 1);
        gameState.getInventory().addFunds(r.getType().getCost());
        gamePanel.updateFundsLabel();
        gamePanel.getInventoryPanel().update();
    }

    public void handleInventoryPlaceButton(ActionEvent e, Item r) {
        if (gameState.getInventory().getSelectedMachine() == null) {
            gameState.getInventory().setSeletedMachine(r);
        } else {
            gameState.getInventory().setSeletedMachine(null);
        }
        gamePanel.getInventoryPanel().update();
    }

    public void handleShopBuyButton(ActionEvent e, Item item) {
        if (gameState.getInventory().getFunds() >= item.getItemType().getCost()) {
            gameState.getInventory().addFunds(-1 * item.getItemType().getCost());
            gameState.getInventory().addResource(item);
            gamePanel.updateFundsLabel();
            gamePanel.getInventoryPanel().update();   
        }
    }

    public void startGame() {
        gamePanel.removeStartMenuPanel();
        gameLoop = new GameLoop(gamePanel, gameEngine);
        gameLoop.start();
    }

    public InputController getInputController() { return inputController; }

}
