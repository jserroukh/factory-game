package model;

import java.awt.Color;

public class GameState {
    
    private int defaultGameWidth;
    private int defaultGameHeight;
    private int gameWidth;
    private int gameHeight;
    private Color gameBgColor;

    private int tileSize;
    private Color startMenuBgColor;
    
    private Inventory inventory;
    private Player player;
    private Map map;
    private Shop shop;

    public GameState() {
        defaultGameWidth = 1080;
        defaultGameHeight = 720;
        gameWidth = defaultGameWidth;
        gameHeight = defaultGameHeight;
        gameBgColor = Color.BLACK;

        tileSize = 70;
        startMenuBgColor = Color.DARK_GRAY;

        inventory = new Inventory();
        player = new Player(this);
        map = new Map();
        shop = new Shop();
    }

    public void setGameDimension(int width, int height) {
        gameWidth = width;
        gameHeight = height;
    }

    public void setDefaultGameDimension() {
        gameWidth = defaultGameWidth;
        gameHeight = defaultGameHeight;
    }

    public int getGameWidth() { return gameWidth; }
    public int getGameHeight() { return gameHeight; }
    public Color getGameBgColor() { return gameBgColor; }
    public int getTileSize() { return tileSize; }
    public Color getStartMenuBgColor() { return startMenuBgColor; }
    public Inventory getInventory() { return inventory; }
    public Player getPlayer() { return player; }
    public Map getMap() { return map; }
    public Shop getShop() { return shop; }

}
