package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import controller.GameController;
import model.GameState;
import model.Inventory;
import model.Map;
import model.Player;
import model.Tile;
import model.machine.Machine;
import util.SaveData;

public class GamePanel extends JPanel {
    private GameState gameState;
    private GameController gameController;

    // Views
    private StartMenuPanel startMenuPanel;
    private InventoryPanel inventoryPanel;
    private ShopPanel shopPanel;
    private MachinePanel machinePanel;
    private JLabel fundsLabel;
    private JButton inventoryButton;
    private TimerPanel playerTimerPanel;

    private Tile clickedTile;

    public GamePanel(GameState gameState) {
        this.gameState = gameState;

        // GamePanel
        setPreferredSize(new Dimension(gameState.getGameWidth(), gameState.getGameHeight()));
        setBackground(gameState.getGameBgColor());
        setLayout(null);
        setDoubleBuffered(true); // Améliore la fluidité

        // Menu de démarrage
        startMenuPanel = new StartMenuPanel(gameState);
        add(startMenuPanel);

        // Panneau d'inventaire
        inventoryPanel = new InventoryPanel(gameState);
        add(inventoryPanel);

        Machine.setGamePanel(this);

        // Views
        createFundsLabel();
        createInventoryButton();
        createSaveButton();
        shopPanel = new ShopPanel(gameState, this);
        machinePanel = new MachinePanel(this, gameState.getInventory());
        playerTimerPanel = new TimerPanel(this, gameState.getGameWidth() / 2 - gameState.getTileSize() / 2, gameState.getGameHeight() / 2 - gameState.getTileSize());
        setFocusable(true);

    }

    private void createFundsLabel() {
        fundsLabel = new JLabel("ARGENT : 0");
        fundsLabel.setForeground(Color.WHITE);
        fundsLabel.setBackground(new Color(0, 0, 0, 200));
        fundsLabel.setOpaque(true);
        fundsLabel.setBounds(10, 520, 130, 30);
        fundsLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(fundsLabel);
    }

    public void updateFundsLabel() {
        fundsLabel.setText("ARGENT : " + gameState.getInventory().getFunds());
    }

    private void createInventoryButton() {
        inventoryButton = new JButton("Inventaire");
        inventoryButton.setFocusable(false);
        inventoryButton.setForeground(Color.WHITE);
        inventoryButton.setBackground(new Color(0, 0, 0, 200));
        inventoryButton.setOpaque(true);
        inventoryButton.setBounds(10, 10, 130, 30);
        inventoryButton.addActionListener(e -> inventoryPanel.toggle());
        add(inventoryButton);
    }

    private void createSaveButton() {
        inventoryButton = new JButton("Sauvegarder");
        inventoryButton.setFocusable(false);
        inventoryButton.setForeground(Color.WHITE);
        inventoryButton.setBackground(new Color(0, 0, 0, 200));
        inventoryButton.setOpaque(true);
        inventoryButton.setBounds(10, 600, 130, 30);
        inventoryButton.addActionListener(e -> SaveData.saveGame(gameState));
        add(inventoryButton);
    }

    public void togglePanels() {
        if (inventoryPanel.isVisible()) {
            inventoryPanel.close();
            machinePanel.close();
        } else {
            inventoryPanel.open();
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        shopPanel.open();

        // Map
        for (int i = 0; i < gameState.getMap().getROWS(); i++) {
            for (int j = 0; j < gameState.getMap().getCOLS(); j++) {
                Tile tile = gameState.getMap().getTile(i, j);
                BufferedImage tileImage = tile.getType().getImage();
                if (tileImage != null) {
                    g2d.drawImage(
                        tileImage,
                        i * gameState.getTileSize() - gameState.getPlayer().getX() + gameState.getGameWidth() / 2 - gameState.getTileSize() / 2,
                        j * gameState.getTileSize() - gameState.getPlayer().getY() + gameState.getGameHeight() / 2 - gameState.getTileSize() / 2,
                        gameState.getTileSize() - 4,
                        gameState.getTileSize() - 4,
                        this
                    );
                }
                if (tile.hasMachine()) {
                    g2d.setColor(tile .getMachine().getType().getColor());
                    g2d.fillRect(
                        i * gameState.getTileSize() - gameState.getPlayer().getX() + gameState.getGameWidth() / 2 - gameState.getTileSize() / 2 + 10,
                        j * gameState.getTileSize() - gameState.getPlayer().getY() + gameState.getGameHeight() / 2 - gameState.getTileSize() / 2 + 10,
                        gameState.getTileSize() - 24,
                        gameState.getTileSize() - 24
                    );
                }
            }
        }

        // Joueur
        BufferedImage playerImage = gameState.getPlayer().getPlayerImage();
        if (playerImage != null) {
            g2d.drawImage(
                playerImage,
                gameState.getGameWidth() / 2 - gameState.getTileSize() / 2,
                gameState.getGameHeight() / 2 - gameState.getTileSize() / 2,
                gameState.getTileSize(),
                gameState.getTileSize(),
                this
            );
        }

        // Timer de minage
        g2d.setColor(Color.YELLOW);
        g2d.fillRect(playerTimerPanel.getX(), playerTimerPanel.getY(), (int) (playerTimerPanel.getProgress()), 20);

        // Machines
        for (Machine m : Machine.getMachines()) {
            m.startProduction();
        }
    }

    public void removeStartMenuPanel() {
        remove(startMenuPanel);
    }

    public ShopPanel getShopPanel() { return shopPanel; }
    public MachinePanel getMachinePanel() { return machinePanel; }
    public Inventory getInventory() { return gameState.getInventory(); }
    public Tile getClickedTile() { return clickedTile; }
    public Player getPlayer() { return gameState.getPlayer(); }
    public Map getMap() { return gameState.getMap(); }
    public int getTILE_SIZE() { return gameState.getTileSize(); }
    public StartMenuPanel getStartMenuPanel() { return startMenuPanel; }
    public InventoryPanel getInventoryPanel() { return inventoryPanel; }
    public TimerPanel getPlayerTimerPanel() { return playerTimerPanel; }

    public void setClickedTile(Tile clickedTile) { this.clickedTile = clickedTile; }
    public void setGameController(GameController gameController) { this.gameController = gameController; }

}