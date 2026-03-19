package controller;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.MouseEvent;

import enums.MachineType;
import enums.TileType;
import model.GameEngine;
import model.GameState;
import model.Tile;
import model.machine.Machine;
import view.GamePanel;
import view.GameView;

public class InputController {

    // Models
    private GameState gameState;
    private GameEngine gameEngine;

    // Views
    private GameView gameView;
    private GamePanel gamePanel;

    // Controllers
    private KeyHandler keyHandler;
    private MouseHandler mouseHandler;

    public InputController(GameState gameState, GameEngine gameEngine, GameView gameView, GamePanel gamePanel) {
        this.gameState = gameState;
        this.gameEngine = gameEngine;
        this.gameView = gameView;
        this.gamePanel = gamePanel;

        // Événements de clavier
        keyHandler = new KeyHandler(this);
        gamePanel.addKeyListener(keyHandler);
        gameEngine.setKeyHandler(keyHandler);

        // Événements de souris
        mouseHandler = new MouseHandler(this);
        gamePanel.addMouseListener(mouseHandler);
    }

    public void togglePanels() {
        gamePanel.togglePanels();
    }

    public void toggleFullscreen() {
        GraphicsDevice device = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        if (device.getFullScreenWindow() == gameView) {
            device.setFullScreenWindow(null);
            gameState.setDefaultGameDimension();
        } else {
            device.setFullScreenWindow(gameView);
            gameState.setGameDimension(gameView.getWidth(), gameView.getHeight());
        }
    }

    public void cheat() {
        gameState.getInventory().addFunds(100);
        gamePanel.updateFundsLabel();
    }
    
    public void handleMouseClick(MouseEvent e) {
        if (!gameState.getPlayer().isCloseTo(e.getX(), e.getY())) {
            return;
        }

        if ( // Si le joueur ne clique pas de case, on arrête
            (e.getX() + gameState.getPlayer().getX() - gameState.getGameWidth() / 2 + gameState.getTileSize() / 2) < 0 ||
            (e.getX() + gameState.getPlayer().getX() - gameState.getGameWidth() / 2 + gameState.getTileSize() / 2) > gameState.getTileSize() * gameState.getMap().getROWS() ||
            (e.getY() + gameState.getPlayer().getY() - gameState.getGameHeight() / 2 + gameState.getTileSize() / 2) < 0 ||
            (e.getY() + gameState.getPlayer().getY() - gameState.getGameHeight() / 2 + gameState.getTileSize() / 2) > gameState.getTileSize() * gameState.getMap().getCOLS()
        ) {
            return;
        }

        Tile tile = gameState.getMap().getTile( // récupère la case cliquée
            (e.getX() + gameState.getPlayer().getX() - gameState.getGameWidth() / 2 + gameState.getTileSize() / 2) / gameState.getTileSize(),
            (e.getY() + gameState.getPlayer().getY() - gameState.getGameHeight() / 2 + gameState.getTileSize() / 2) / gameState.getTileSize()
        );

        if (tile.hasMachine()) {
            gamePanel.getShopPanel().close();
            if (gamePanel.getMachinePanel().getMachine() != null && !gamePanel.getMachinePanel().getMachine().equals(tile.getMachine())) {
                gamePanel.getMachinePanel().close();
            }
            gamePanel.getMachinePanel().setMachine(tile.getMachine());
            gamePanel.getMachinePanel().toggle();
            return;
        }
        
        if ( // place une machine si elle est sélectionnée et placable sur la case cliquée
            gameState.getInventory().getSelectedMachine() != null &&
            ((MachineType) gameState.getInventory().getSelectedMachine().getType()).placableOnTile(tile)
        ) {
            tile.setMachine((Machine) ((MachineType) gameState.getInventory().getSelectedMachine().getItemType()).createInstance(gameState.getInventory().getSelectedMachine().getMachineVariant()));
            tile.getMachine().setWorkedTile(tile);
            gameState.getInventory().removeResource(gameState.getInventory().getSelectedMachine(), 1);
            gameState.getInventory().setSeletedMachine(null);
            gamePanel.getInventoryPanel().update();
            return;
        }

        if (tile.getType() == TileType.IRON || tile.getType() == TileType.COAL || tile.getType() == TileType.TREE) {
            gamePanel.setClickedTile(tile);
            gamePanel.getPlayerTimerPanel().start();                    
        }
    }

}
