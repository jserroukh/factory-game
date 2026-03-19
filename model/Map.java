package model;

import java.util.Random;

import enums.TileType;

public class Map {
    
    private final int ROWS;
    private final int COLS;
    private Tile[][] grid;

    public Map() {

        ROWS = 20;
        COLS = 20;
        this.grid = new Tile[ROWS][COLS];

        // Initialise la carte avec des tuiles par défaut
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                this.grid[i][j] = new Tile();
            }
        }

        setupMinerals();
        setupPlants();

        grid[10][10].setType(TileType.SPAWNPOINT); // ajout de la case d'apparition du joueur
        grid[COLS / 2][0].setType(TileType.MARKET); // ajout de la case magasin
    }

    private void setupMinerals() {
        // Fer
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.IRON, getRandomInt(2, 3));
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.IRON, getRandomInt(2, 3));

        // Charbon
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.COAL, getRandomInt(2, 4));
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.COAL, getRandomInt(2, 4));
    }

    private void setupPlants() {
        // Bois
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.TREE, getRandomInt(4, 5));
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.TREE, getRandomInt(4, 5));
        setupVein(getRandomInt(ROWS), getRandomInt(COLS), TileType.TREE, getRandomInt(4, 5));
    }

    public static int getRandomInt(int min, int max) {
        Random rand = new Random();
        return rand.nextInt(max - min) + min;
    }

    public static int getRandomInt(int max) {
        return getRandomInt(0, max);
    }

    public void setupVein(int row, int col, TileType tileType, int radius) { // le minerai tileType apparait dans une cercle de rayon radius de centre grid[row,col]
        for (int i = -radius + 1; i < radius; i++) {
            for (int j = -radius + 1; j < radius; j++) {
                if (
                    row + i >= 0 && row + i < ROWS && // si la tuile est contenue dans la grille
                    col + j >= 0 && col + j < COLS &&
                    Math.random() < 0.6 && // 60% de chance de faire apparaître un minerai
                    (i * i + j * j) < Math.pow(radius - 0.5, 2) // dans les limites du cercle 
                ) { 
                    grid[row + i][col + j].setType(tileType);
                }
            }
        }
    }

    public Tile getTile(int row, int col) {
        return grid[row][col];
    }

    public int getROWS() { return ROWS; }
    public int getCOLS() { return COLS; }
    public Tile[][] getGrid() { return grid; }

    public void setGrid(Tile[][] grid) { this.grid = grid; }

}
