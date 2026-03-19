package model.machine;

import java.util.ArrayList;

import javax.swing.Timer;

import enums.MachineType;
import enums.MachineVariant;
import enums.ResourceType;
import model.Item;
import model.Tile;
import view.GamePanel;

public abstract class Machine {

    MachineType machineType;
    MachineVariant machineVariant;
    int storageLimit;
    int productionTime; // durée d'obtention d'une unité de ressource en ms
    int progress;
    Tile workedTile;
    Timer timer;
    
    // Entrant
    ArrayList<ResourceType> inputResourceTypes;
    ArrayList<Item> inputResources;

    // Sortant
    ResourceType outputResourceType;
    Item outputResource;
    
    static GamePanel gamePanel;
    static ArrayList<Machine> machines = new ArrayList<>();

    Machine(MachineType machineType, int storageLimit, int productionTime, MachineVariant machineVariant) {
        this.machineType = machineType;
        this.storageLimit = storageLimit;
        this.productionTime = productionTime;
        this.machineVariant = machineVariant;
        machines.add(this);
        progress = 0;

        switch (machineVariant) {
            case MachineVariant.FAST:
                this.productionTime /= 2;
                break;
            case MachineVariant.XL:
                this.storageLimit *= 2;
                break;
            default:
                break;
        }
    }

    public void setWorkedTile(Tile tile) {
        workedTile = tile;
        if (outputResourceType == null) {
            outputResourceType = tile.getType().getResourceType();
        }
        outputResource = new Item(outputResourceType, 0);
    }

    public void startProduction() {}

    public MachineType getType() { return machineType; }
    public Item getOutputResource() { return outputResource; }
    public ResourceType getOutputResourceType() { return outputResourceType; }
    public ArrayList<Item> getInputResources() { return inputResources; }
    public static ArrayList<Machine> getMachines() { return machines; }
    public MachineVariant getMachineVariant() { return machineVariant; }
    
    public static void setGamePanel(GamePanel gamePanel) { Machine.gamePanel = gamePanel; }

}
