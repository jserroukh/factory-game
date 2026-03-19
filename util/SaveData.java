package util;

import java.io.*;
import java.util.ArrayList;

import enums.MachineType;
import enums.MachineVariant;
import model.GameState;
import model.Item;
import model.Tile;
import model.machine.Machine;

public class SaveData {

    private static String filePath = "save.txt";

    public static void saveGame(GameState gameState) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            // Sauvegarde de la carte
            writer.write("Map:\n");
            Tile[][] grid = gameState.getMap().getGrid();
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[i].length; j++) {
                    writer.write(grid[i][j].toString() + " ");
                }         
                writer.write("\n");
            }

            // Sauvegarde des ressources
            writer.write("Resources:\n");
            for (Item item : gameState.getInventory().getResources()) {
                writer.write(item.toString() + "\n");
            }

            // Sauvegarde des machines
            writer.write("Machines:\n");
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[i].length; j++) {
                    if (grid[i][j].hasMachine()) {
                        writer.write(i + "," + j + "," + grid[i][j].getMachine().getType().getName() + "," + grid[i][j].getMachine().getMachineVariant().getName() + "\n");
                    }
                }         
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadGame(GameState gameState) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean isResourceSection = false;
            boolean isMapSection = false;
            boolean isMachinesSection = false;
            ArrayList<Item> resources = new ArrayList<>();
            Tile[][] grid = new Tile[gameState.getMap().getROWS()][gameState.getMap().getCOLS()];
            int gridCounter = 0;

            while ((line = reader.readLine()) != null) {
                if (line.equals("Resources:")) {
                    isResourceSection = true;
                    isMapSection = false;
                    isMachinesSection = false;
                } else if (line.equals("Map:")) {
                    isResourceSection = false;
                    isMapSection = true;
                    isMachinesSection = false;
                } else if (line.equals("Machines:")) {
                    isMachinesSection = true;
                    isMapSection = false;
                    isResourceSection = false;
                } else if (isResourceSection) {
                    
                    Item item = new Item(null, 0);
                    item.fromString(line);
                    gameState.getInventory().addResource(item);

                } else if (isMapSection) {

                    String[] tiles = line.split(" ");
                    int lineCounter = 0;
                    Tile[] row = new Tile[tiles.length];
                    for (String tileStr : tiles) {
                        Tile tile = new Tile();
                        tile.fromString(tileStr);
                        row[lineCounter++] = tile;
                    }
                    grid[gridCounter++] = row;
                    gameState.getMap().setGrid(grid);

                } else if (isMachinesSection) {
                    String[] parts = line.split(",");
                    MachineVariant machineVariant;
                    if (parts.length > 3) {
                        machineVariant = MachineVariant.getFromName(parts[3]);
                    }
                    machineVariant = MachineVariant.DEFAULT;
                    gameState.getMap().getTile(Integer.valueOf(parts[0]), Integer.valueOf(parts[1])).setMachine((Machine) MachineType.getFromName(parts[2]).createInstance(machineVariant));
                    gameState.getMap().getTile(Integer.valueOf(parts[0]), Integer.valueOf(parts[1])).getMachine().setWorkedTile(gameState.getMap().getTile(Integer.valueOf(parts[0]), Integer.valueOf(parts[1])));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}